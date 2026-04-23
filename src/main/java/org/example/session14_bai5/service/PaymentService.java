package org.example.session14_bai5.service;

import org.example.session14_bai5.dto.CartItemInput;
import org.example.session14_bai5.model.CustomerOrder;
import org.example.session14_bai5.model.OrderDetail;
import org.example.session14_bai5.model.Product;
import org.example.session14_bai5.model.Wallet;
import org.example.session14_bai5.repository.CustomerOrderRepository;
import org.example.session14_bai5.repository.OrderDetailRepository;
import org.example.session14_bai5.repository.ProductRepository;
import org.example.session14_bai5.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class PaymentService {

    private final ProductRepository productRepository;
    private final WalletRepository walletRepository;
    private final CustomerOrderRepository customerOrderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final VendorCheckoutService vendorCheckoutService;
    private final PaymentLogService paymentLogService;

    public PaymentService(ProductRepository productRepository,
                          WalletRepository walletRepository,
                          CustomerOrderRepository customerOrderRepository,
                          OrderDetailRepository orderDetailRepository,
                          VendorCheckoutService vendorCheckoutService,
                          PaymentLogService paymentLogService) {
        this.productRepository = productRepository;
        this.walletRepository = walletRepository;
        this.customerOrderRepository = customerOrderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.vendorCheckoutService = vendorCheckoutService;
        this.paymentLogService = paymentLogService;
    }

    @Transactional
    public String payMultiVendorOrder(List<CartItemInput> cartItems) {
        try {
            if (cartItems == null || cartItems.isEmpty()) {
                throw new RuntimeException("Giỏ hàng đang trống");
            }

            Set<Long> productIds = new HashSet<>();
            for (CartItemInput item : cartItems) {
                if (item.getProductId() == null) {
                    throw new RuntimeException("Mã sản phẩm không được để trống");
                }
                if (item.getQuantity() == null || item.getQuantity() <= 0) {
                    throw new RuntimeException("Số lượng phải lớn hơn 0");
                }
                productIds.add(item.getProductId());
            }

            List<Product> productList = productRepository.findAllById(productIds);
            Map<Long, Product> productMap = new HashMap<>();
            for (Product product : productList) {
                productMap.put(product.getId(), product);
            }

            double totalAmount = 0;
            for (CartItemInput item : cartItems) {
                Product product = productMap.get(item.getProductId());
                if (product == null) {
                    throw new RuntimeException("Có sản phẩm không tồn tại trong hệ thống");
                }
                totalAmount += product.getPrice() * item.getQuantity();
            }

            Wallet wallet = walletRepository.findById(1L).orElse(null);
            if (wallet == null) {
                throw new RuntimeException("Không tìm thấy ví khách hàng");
            }

            if (wallet.getBalance() < totalAmount) {
                throw new RuntimeException("Số dư ví không đủ để thanh toán");
            }

            Map<Long, List<CartItemInput>> vendorGroups = new HashMap<>();
            for (CartItemInput item : cartItems) {
                Product product = productMap.get(item.getProductId());
                vendorGroups.computeIfAbsent(product.getVendorId(), k -> new ArrayList<>()).add(item);
            }

            for (Map.Entry<Long, List<CartItemInput>> entry : vendorGroups.entrySet()) {
                vendorCheckoutService.processVendorItems(entry.getValue(), productMap);
            }

            wallet.setBalance(wallet.getBalance() - totalAmount);
            walletRepository.save(wallet);

            CustomerOrder order = new CustomerOrder();
            order.setTotalAmount(totalAmount);
            order.setStatus("PAID");
            order.setCreatedAt(LocalDateTime.now());
            customerOrderRepository.save(order);

            for (CartItemInput item : cartItems) {
                Product product = productMap.get(item.getProductId());

                OrderDetail detail = new OrderDetail();
                detail.setOrderId(order.getId());
                detail.setProductId(product.getId());
                detail.setVendorId(product.getVendorId());
                detail.setQuantity(item.getQuantity());
                detail.setPrice(product.getPrice());
                orderDetailRepository.save(detail);
            }

            return "Thanh toán thành công. Mã đơn hàng: " + order.getId() + " | Tổng tiền: " + totalAmount;
        } catch (Exception e) {
            paymentLogService.saveLog("FAILED", e.getMessage());
            throw new RuntimeException("Thanh toán thất bại, toàn bộ giao dịch đã rollback. Lý do: " + e.getMessage());
        }
    }
}
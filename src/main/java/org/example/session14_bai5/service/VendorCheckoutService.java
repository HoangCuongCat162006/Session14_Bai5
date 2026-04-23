package org.example.session14_bai5.service;

import org.example.session14_bai5.dto.CartItemInput;
import org.example.session14_bai5.model.Product;
import org.example.session14_bai5.model.Vendor;
import org.example.session14_bai5.repository.ProductRepository;
import org.example.session14_bai5.repository.VendorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class VendorCheckoutService {

    private final ProductRepository productRepository;
    private final VendorRepository vendorRepository;

    public VendorCheckoutService(ProductRepository productRepository, VendorRepository vendorRepository) {
        this.productRepository = productRepository;
        this.vendorRepository = vendorRepository;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void processVendorItems(List<CartItemInput> items, Map<Long, Product> productMap) {
        if (items == null || items.isEmpty()) {
            return;
        }

        double vendorAmount = 0;
        Long vendorId = null;

        for (CartItemInput item : items) {
            Product product = productMap.get(item.getProductId());

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new RuntimeException("Số lượng phải lớn hơn 0");
            }

            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Sản phẩm " + product.getName() + " không đủ hàng trong kho");
            }

            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);

            vendorAmount += product.getPrice() * item.getQuantity();
            vendorId = product.getVendorId();
        }

        Vendor vendor = vendorRepository.findById(vendorId).orElse(null);
        if (vendor == null) {
            throw new RuntimeException("Vendor không tồn tại");
        }

        vendor.setBalance(vendor.getBalance() + vendorAmount);
        vendorRepository.save(vendor);
    }
}
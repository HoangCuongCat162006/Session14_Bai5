package org.example.session14_bai5.runner;

import org.example.session14_bai5.dto.CartItemInput;
import org.example.session14_bai5.service.PaymentService;
import org.example.session14_bai5.service.ProductService;
import org.example.session14_bai5.service.ReportService;
import org.example.session14_bai5.service.WalletService;
import org.example.session14_bai5.util.InputUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class ConsoleMenuRunner implements CommandLineRunner {

    private final WalletService walletService;
    private final ProductService productService;
    private final PaymentService paymentService;
    private final ReportService reportService;

    public ConsoleMenuRunner(WalletService walletService,
                             ProductService productService,
                             PaymentService paymentService,
                             ReportService reportService) {
        this.walletService = walletService;
        this.productService = productService;
        this.paymentService = paymentService;
        this.reportService = reportService;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n==============================");
            System.out.println(" RIKKEI FLASH-PAYMENT SYSTEM ");
            System.out.println("==============================");
            System.out.println("1. Nạp tiền ví");
            System.out.println("2. Xem danh sách sản phẩm & kho");
            System.out.println("3. Thanh toán đơn hàng đa bên");
            System.out.println("4. Thống kê doanh thu");
            System.out.println("0. Thoát");

            int choice = InputUtil.readInt(scanner, "Chọn chức năng: ");

            switch (choice) {
                case 1:
                    double amount = InputUtil.readDouble(scanner, "Nhập số tiền nạp: ");
                    System.out.println(walletService.deposit(amount));
                    walletService.showWallet();
                    break;

                case 2:
                    productService.showAllProducts();
                    walletService.showWallet();
                    break;

                case 3:
                    productService.showAllProducts();

                    int itemCount = InputUtil.readInt(scanner, "Nhập số loại sản phẩm muốn mua: ");
                    if (itemCount <= 0) {
                        System.out.println("Số loại sản phẩm phải lớn hơn 0");
                        break;
                    }

                    List<CartItemInput> cartItems = new ArrayList<>();
                    for (int i = 1; i <= itemCount; i++) {
                        long productId = InputUtil.readLong(scanner, "Nhập productId thứ " + i + ": ");
                        int quantity = InputUtil.readInt(scanner, "Nhập quantity thứ " + i + ": ");
                        cartItems.add(new CartItemInput(productId, quantity));
                    }

                    try {
                        String result = paymentService.payMultiVendorOrder(cartItems);
                        System.out.println(result);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    reportService.showRevenueReport();
                    walletService.showWallet();
                    break;

                case 0:
                    System.out.println("Thoát chương trình");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}
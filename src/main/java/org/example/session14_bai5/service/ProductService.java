package org.example.session14_bai5.service;

import org.example.session14_bai5.model.Product;
import org.example.session14_bai5.model.Vendor;
import org.example.session14_bai5.repository.ProductRepository;
import org.example.session14_bai5.repository.VendorRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final VendorRepository vendorRepository;

    public ProductService(ProductRepository productRepository, VendorRepository vendorRepository) {
        this.productRepository = productRepository;
        this.vendorRepository = vendorRepository;
    }

    public void showAllProducts() {
        List<Product> products = productRepository.findAll();
        List<Vendor> vendors = vendorRepository.findAll();

        Map<Long, String> vendorMap = new HashMap<>();
        for (Vendor vendor : vendors) {
            vendorMap.put(vendor.getId(), vendor.getName());
        }

        System.out.println("\n===== DANH SÁCH SẢN PHẨM =====");
        for (Product product : products) {
            System.out.println("ID: " + product.getId()
                    + " | Tên: " + product.getName()
                    + " | Giá: " + product.getPrice()
                    + " | Kho: " + product.getStock()
                    + " | Vendor: " + vendorMap.get(product.getVendorId()));
        }
    }
}
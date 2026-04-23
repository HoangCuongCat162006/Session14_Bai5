package org.example.session14_bai5.service;

import org.example.session14_bai5.model.Vendor;
import org.example.session14_bai5.repository.OrderDetailRepository;
import org.example.session14_bai5.repository.VendorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final VendorRepository vendorRepository;
    private final OrderDetailRepository orderDetailRepository;

    public ReportService(VendorRepository vendorRepository, OrderDetailRepository orderDetailRepository) {
        this.vendorRepository = vendorRepository;
        this.orderDetailRepository = orderDetailRepository;
    }

    public void showRevenueReport() {
        List<Vendor> vendors = vendorRepository.findAll();

        System.out.println("\n===== THỐNG KÊ DOANH THU =====");
        for (Vendor vendor : vendors) {
            Double revenue = orderDetailRepository.sumRevenueByVendorId(vendor.getId());
            System.out.println("Vendor: " + vendor.getName()
                    + " | Doanh thu: " + revenue
                    + " | Số dư hiện tại: " + vendor.getBalance());
        }
    }
}
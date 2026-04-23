package org.example.session14_bai5.repository;

import org.example.session14_bai5.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

    @Query("select coalesce(sum(od.price * od.quantity), 0) from OrderDetail od where od.vendorId = ?1")
    Double sumRevenueByVendorId(Long vendorId);
}
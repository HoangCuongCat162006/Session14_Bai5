package org.example.session14_bai5.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer stock;

    @Column(name = "vendor_id", nullable = false)
    private Long vendorId;

    public Product() {
    }

    public Product(Long id, String name, Double price, Integer stock, Long vendorId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.vendorId = vendorId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }
}
package org.example.session14_bai5.dto;

public class CartItemInput {
    private Long productId;
    private Integer quantity;

    public CartItemInput() {
    }

    public CartItemInput(Long productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
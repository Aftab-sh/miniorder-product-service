package com.miniorder.product.dto;

public class StockResponse {

    private Long productId;
    private Integer availableQuantity;

    public StockResponse(Long productId, Integer availableQuantity) {
        this.productId = productId;
        this.availableQuantity = availableQuantity;
    }

    public Long getProductId() {
        return productId;
    }

    public Integer getAvailableQuantity() {
        return availableQuantity;
    }
}
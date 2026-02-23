package com.example.commercial.dto;

public class PurchaseRequestDto {
    private Long productId;
    private int quantityBought;
    


    public PurchaseRequestDto() {
    }


    public PurchaseRequestDto(Long productId, int quantityBought) {
        this.productId = productId;
        this.quantityBought = quantityBought;
        
    }


    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public int getQuantityBought() {
        return quantityBought;
    }
    public void setQuantityBought(int quantityBought) {
        this.quantityBought = quantityBought;
    }
   
}

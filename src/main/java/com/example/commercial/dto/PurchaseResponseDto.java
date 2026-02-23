package com.example.commercial.dto;

public class PurchaseResponseDto {
    private Long id;
    private Long productId;
    private int quantityBought;
    private double subTotal;
    private String productName;


    public PurchaseResponseDto() {
    }


    public PurchaseResponseDto(Long id, Long productId, int quantityBought, double subTotal, String productName) {
        this.id = id;
        this.productId = productId;
        this.quantityBought = quantityBought;
        this.subTotal = subTotal;
        this.productName = productName;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
    public double getSubTotal() {
        return subTotal;
    }
    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }
    public String getProductName()
    {
        return productName;
    }
    public void setProductName(String productName)
    {
        this.productName = productName;
    }

}

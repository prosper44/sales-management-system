package com.example.commercial.dto;

public class ProductRequestDto {
    
    private String productName;
    private int quantityAvailable;
    private double productPrice;

    public ProductRequestDto() {
    }

    public ProductRequestDto(String productName, int quantityAvailable, double productPrice) {
        
        this.productName = productName;
        this.quantityAvailable = quantityAvailable;
        this.productPrice = productPrice;
    }

  
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public int getQuantityAvailable() {
        return quantityAvailable;
    }
    public void setQuantityAvailable(int quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }
    public double getProductPrice() {
        return productPrice;
    }
    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }
}

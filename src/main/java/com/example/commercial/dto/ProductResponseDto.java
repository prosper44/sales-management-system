package com.example.commercial.dto;

public class ProductResponseDto {
    private Long id;
    
    private String productName;
    private int quantityAvailable;
    private double productPrice;


    public ProductResponseDto() {
    }


    public ProductResponseDto(Long id, String productName, int quantityAvailable, double productPrice) {
        this.id = id;
       
        this.productName = productName;
        this.quantityAvailable = quantityAvailable;
        this.productPrice = productPrice;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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

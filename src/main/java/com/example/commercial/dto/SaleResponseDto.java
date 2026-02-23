package com.example.commercial.dto;

import java.util.List;

public class SaleResponseDto {
    private Long id;
    
    private Long customerId;
    private List<String> productNames;
    private List<Integer> quantities;
    private int quantity;
    private double totalAmount;


    public SaleResponseDto() {
    }


    public SaleResponseDto(Long id,  Long customerId, int quantity, double totalAmount, List<String> productNames, List<Integer> quantities) {
        this.id = id;
       
        this.customerId = customerId;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.productNames = productNames;
        this.quantities = quantities;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
  
    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<String> getProductNames()
    {
        return productNames;
    }

    public void setProductNames(List<String> productNames)
    {
        this.productNames = productNames;
    }
    public List<Integer> getQuantities()
    {
        return quantities;
    }

    public void setQuantities(List<Integer> quantities)
    {
        this.quantities = quantities;
    }
}

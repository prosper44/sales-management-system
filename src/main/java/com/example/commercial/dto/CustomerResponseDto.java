package com.example.commercial.dto;

public class CustomerResponseDto {
    private Long id;
   
    private String customerName;
    private String customerPhone;
    private String customerAddress;
    private String customerGender;


    public CustomerResponseDto() {
    }


    public CustomerResponseDto(Long id, String customerName, String customerPhone,
            String customerAddress, String customerGender) {
        this.id = id;
        
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.customerAddress = customerAddress;
        this.customerGender = customerGender;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public String getCustomerPhone() {
        return customerPhone;
    }
    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }
    public String getCustomerAddress() {
        return customerAddress;
    }
    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }
    public String getCustomerGender() {
        return customerGender;
    }
    public void setCustomerGender(String customerGender) {
        this.customerGender = customerGender;
    }

}

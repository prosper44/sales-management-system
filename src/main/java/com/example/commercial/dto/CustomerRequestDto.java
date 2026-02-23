package com.example.commercial.dto;

public class CustomerRequestDto {
    
    private String customerName;
    private String customerPhone;
    private String customerGender;
    private String customerAddress;


    public CustomerRequestDto() {
    }


    public CustomerRequestDto(String customerName, String customerPhone, String customerGender,
            String customerAddress) {
        
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.customerGender = customerGender;
        this.customerAddress = customerAddress;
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
    public String getCustomerGender() {
        return customerGender;
    }
    public void setCustomerGender(String customerGender) {
        this.customerGender = customerGender;
    }
    public String getCustomerAddress() {
        return customerAddress;
    }
    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }
}

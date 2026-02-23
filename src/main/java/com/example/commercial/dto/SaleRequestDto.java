package com.example.commercial.dto;

import java.util.ArrayList;
import java.util.List;


public class SaleRequestDto {
   
    private Long customerId;
  

    private List<PurchaseRequestDto> purchaseRequestDtos = new ArrayList<>();


    public SaleRequestDto() {
    }


    public SaleRequestDto(Long productId, Long customerId,  List<PurchaseRequestDto> purchaseRequestDtos) {
       
        this.customerId = customerId;
      
       
        this.purchaseRequestDtos = purchaseRequestDtos;
    }



    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
   

    public List<PurchaseRequestDto> getPurchaseRequestDtos()
    {
        return purchaseRequestDtos;
    }

    public void setPurchaseRequestDtos(List<PurchaseRequestDto> purchaseRequestDtos)
    {
        this.purchaseRequestDtos = purchaseRequestDtos;
    }
}

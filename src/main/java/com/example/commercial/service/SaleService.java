package com.example.commercial.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.commercial.demo.Customer;
import com.example.commercial.demo.Product;
import com.example.commercial.demo.Purchase;
import com.example.commercial.demo.Sale;
import com.example.commercial.dto.PurchaseRequestDto;
import com.example.commercial.dto.SaleRequestDto;
import com.example.commercial.dto.SaleResponseDto;
import com.example.commercial.exception.CustomerNotFoundException;
import com.example.commercial.repository.CustomerRepository;
import com.example.commercial.repository.ProductRepository;
import com.example.commercial.repository.SaleRepository;


@Service
public class SaleService {
    private final SaleRepository saleRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public SaleService (SaleRepository saleRepository, CustomerRepository customerRepository, ProductRepository productRepository)
    {
        this.saleRepository = saleRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public SaleResponseDto create(SaleRequestDto saleRequestDto)
    {

        Customer customer = customerRepository.findById(saleRequestDto.getCustomerId()).orElseThrow(()->new CustomerNotFoundException("customer not found"));
       
        int finalQuantity = 0;
        double finalAmount = 0;

       

        List<Purchase> purchases = new ArrayList<>();
        
        Sale sale = new Sale();
        sale.setCustomer(customer);
        for(PurchaseRequestDto item : saleRequestDto.getPurchaseRequestDtos())
        {
             Product product = productRepository.findById(item.getProductId()).orElseThrow(()-> new CustomerNotFoundException("product not found"));
            
             
             if(product.getQuantityAvailable() < item.getQuantityBought())
             {
                throw new CustomerNotFoundException("stock not avalaible");
             }
             product.setQuantityAvailable(product.getQuantityAvailable() - item.getQuantityBought());
             productRepository.save(product);

             double amount = product.getPrice() * item.getQuantityBought();
             finalAmount += amount;

             finalQuantity += item.getQuantityBought();

             

             Purchase purchase = new Purchase();

             purchase.setQuantityBought(item.getQuantityBought());
             purchase.setSubTotal(amount);
             purchase.setProduct(product);   
             purchase.setSale(sale);
             purchases.add(purchase);
        }

        
        sale.setQuantityBought(finalQuantity);
        sale.setTotalAmount(finalAmount);
        
        sale.setPurchases(purchases);
    

       

        return mapToResponseDto(saleRepository.save(sale));
        
    }

    public List<SaleResponseDto> getAll()
    {
        List<Sale> sales = saleRepository.findAll();
        return sales.stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    public SaleResponseDto mapToResponseDto(Sale sale)
    {
        
        List<String> productNames = sale.getPurchases() == null ? new ArrayList<>() : sale.getPurchases().stream().map(pi-> pi.getProduct().getProductName()).collect(Collectors.toList());
        List<Integer> quantities = sale.getPurchases() == null ? new ArrayList<>() : sale.getPurchases().stream().map(pi->pi.getQuantityBought()).collect(Collectors.toList());
        
        SaleResponseDto saleResponseDto = new SaleResponseDto();
        
        saleResponseDto.setId(sale.getId());
        saleResponseDto.setCustomerId(sale.getCustomer().getId());
        saleResponseDto.setProductNames(productNames);
        saleResponseDto.setQuantities(quantities);
        saleResponseDto.setQuantity(sale.getQuantityBought());
        saleResponseDto.setTotalAmount(sale.getTotalAmount());

        return saleResponseDto;
    }
}

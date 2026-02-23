package com.example.commercial.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.commercial.demo.Product;
import com.example.commercial.demo.Purchase;
import com.example.commercial.dto.PurchaseRequestDto;
import com.example.commercial.dto.PurchaseResponseDto;
import com.example.commercial.exception.CustomerNotFoundException;
import com.example.commercial.repository.ProductRepository;
import com.example.commercial.repository.PurchaseRepository;


@Service
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final ProductRepository productRepository;

    public PurchaseService(PurchaseRepository purchaseRepository, ProductRepository productRepository)
    {
        this.purchaseRepository = purchaseRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public PurchaseResponseDto create(PurchaseRequestDto purchaseRequestDto)
    {
        if( productRepository.findById(purchaseRequestDto.getProductId()).isEmpty())
            throw new CustomerNotFoundException("customer not found");
        
        Product product = productRepository.findById(purchaseRequestDto.getProductId()).get();
        Purchase purchase = new Purchase();

        if(product.getQuantityAvailable() < purchaseRequestDto.getQuantityBought())
        {
            throw new RuntimeException("no stock available");
        }
        product.setQuantityAvailable(product.getQuantityAvailable() - purchaseRequestDto.getQuantityBought());
        productRepository.save(product);

        purchase.setSubTotal(purchaseRequestDto.getQuantityBought() * product.getPrice());
        purchase.setQuantityBought(purchaseRequestDto.getQuantityBought());
        purchase.setProductName(product.getProductName());
        purchase.setProduct(product);
    

        return mapToResponseDto(purchaseRepository.save(purchase));
       

    }

    
        public List<PurchaseResponseDto> getAll()
        {
            List<Purchase> purchases = purchaseRepository.findAll();
            return purchases.stream().map(this::mapToResponseDto).collect(Collectors.toList());
        }

    public PurchaseResponseDto mapToResponseDto(Purchase purchase)
    {
        PurchaseResponseDto purchaseResponseDto = new PurchaseResponseDto();

        purchaseResponseDto.setId(purchase.getId());
        purchaseResponseDto.setProductId(purchase.getProduct().getId());
        purchaseResponseDto.setProductName(purchase.getProduct().getProductName());
        purchaseResponseDto.setQuantityBought(purchase.getQuantityBought());
        purchaseResponseDto.setSubTotal(purchase.getSubTotal());

        return purchaseResponseDto;
    }
}

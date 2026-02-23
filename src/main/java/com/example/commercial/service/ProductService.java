package com.example.commercial.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.commercial.demo.Product;
import com.example.commercial.dto.ProductRequestDto;
import com.example.commercial.dto.ProductResponseDto;
import com.example.commercial.repository.ProductRepository;


@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    public ProductResponseDto create(ProductRequestDto productRequestDto)
    {
        Product product = new Product();

        product.setProductName(productRequestDto.getProductName());
        product.setPrice(productRequestDto.getProductPrice());
        product.setQuantityAvailable(productRequestDto.getQuantityAvailable());

        return mapToResponseDto(productRepository.save(product));

    }

    public List<ProductResponseDto> getAll()
    {
        List<Product> products = productRepository.findAll();
        return products.stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    public ProductResponseDto mapToResponseDto(Product product)
    {
        ProductResponseDto productResponseDto = new ProductResponseDto();

        productResponseDto.setId(product.getId());
        productResponseDto.setProductName(product.getProductName());
        productResponseDto.setProductPrice(product.getPrice());
        productResponseDto.setQuantityAvailable(product.getQuantityAvailable());

        return productResponseDto;
    }
}

package com.example.commercial.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.commercial.dto.ProductRequestDto;
import com.example.commercial.dto.ProductResponseDto;

import com.example.commercial.service.ProductService;


@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService = productService;
    }

    @PostMapping
    public ProductResponseDto create(@RequestBody ProductRequestDto productRequestDto)
    {
        return productService.create(productRequestDto);
        
    }

    @GetMapping
    public List<ProductResponseDto> getAll()
    {
        return productService.getAll();
    }

}

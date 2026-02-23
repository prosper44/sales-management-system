package com.example.commercial.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.commercial.dto.SaleRequestDto;
import com.example.commercial.dto.SaleResponseDto;
import com.example.commercial.service.SaleService;


@RestController
@RequestMapping("/sales")
public class SaleController {
    private final SaleService saleService;

    public SaleController(SaleService saleService)
    {
        this.saleService = saleService;
    }

    @PostMapping
    public SaleResponseDto create(@RequestBody SaleRequestDto saleRequestDto)
    {
        return saleService.create(saleRequestDto);
    }

    @GetMapping
    public List<SaleResponseDto> getAll()
    {
        return saleService.getAll();
    }
}

package com.example.commercial.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.commercial.dto.PurchaseRequestDto;
import com.example.commercial.dto.PurchaseResponseDto;
import com.example.commercial.service.PurchaseService;


@RestController
@RequestMapping("/purchases")
public class PurchaseControl {
    private final PurchaseService purchaseService;

    public PurchaseControl(PurchaseService purchaseService)
    {
        this.purchaseService = purchaseService;
    }

    @PostMapping
    public PurchaseResponseDto create(@RequestBody PurchaseRequestDto purchaseRequestDo)
    {
        return purchaseService.create(purchaseRequestDo);
    }

    @GetMapping
    public List<PurchaseResponseDto> getAll()
    {
        return purchaseService.getAll();
    }
}

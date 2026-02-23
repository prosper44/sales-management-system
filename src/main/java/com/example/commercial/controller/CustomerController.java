package com.example.commercial.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.commercial.dto.CustomerRequestDto;
import com.example.commercial.dto.CustomerResponseDto;

import com.example.commercial.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService)
    {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerResponseDto create(@RequestBody CustomerRequestDto customerRequestDto)
    {
        return customerService.create(customerRequestDto);
    }

    @GetMapping
    public List<CustomerResponseDto> getAll()
    {
        return customerService.getAll();
    }

    @PutMapping("/{id}")
    public CustomerResponseDto update(@PathVariable Long id, @RequestBody CustomerRequestDto customerRequestDto)
    {
        return customerService.update(customerRequestDto, id);
    }
}

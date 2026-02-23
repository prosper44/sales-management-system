package com.example.commercial.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.commercial.demo.Customer;
import com.example.commercial.dto.CustomerRequestDto;
import com.example.commercial.dto.CustomerResponseDto;
import com.example.commercial.exception.CustomerNotFoundException;
import com.example.commercial.repository.CustomerRepository;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository)
    {
        this.customerRepository = customerRepository;

    }

    public CustomerResponseDto create(CustomerRequestDto customerRequestDto)
    {
        Customer customer = new Customer();
        customer.setCustomerName(customerRequestDto.getCustomerName());
        customer.setCustomerAddress(customerRequestDto.getCustomerAddress());
        customer.setCustomerGender(customerRequestDto.getCustomerGender());
        customer.setCustomerPhone((customerRequestDto.getCustomerPhone()));
        
        return mapToResponseDto(customerRepository.save(customer));
    }

    public List<CustomerResponseDto> getAll()
    {
        List<Customer> customers = customerRepository.findAll();

        return customers.stream().map(this::mapToResponseDto).collect(Collectors.toList());

    }


    public CustomerResponseDto update(CustomerRequestDto customerRequestDto, Long id)
    {
        Customer customer = customerRepository.findById(id).orElseThrow(()->new CustomerNotFoundException("customer not found"));

        customer.setCustomerName(customerRequestDto.getCustomerName());
        customer.setCustomerAddress(customerRequestDto.getCustomerAddress());
        customer.setCustomerGender(customerRequestDto.getCustomerGender());
        customer.setCustomerPhone(customerRequestDto.getCustomerPhone());
        
        return mapToResponseDto(customerRepository.save(customer));
    }

    public CustomerResponseDto mapToResponseDto(Customer customer)
    {
        CustomerResponseDto customerResponseDto = new CustomerResponseDto();

        customerResponseDto.setId(customer.getId());
        customerResponseDto.setCustomerName(customer.getCustomerName());
        customerResponseDto.setCustomerAddress(customer.getCustomerAddress());
        customerResponseDto.setCustomerGender(customer.getCustomerGender());
        customerResponseDto.setCustomerPhone(customer.getCustomerPhone());

        return customerResponseDto;
    }
}

package com.ibank.customerservice.service;

import com.ibank.customerservice.entity.Customer;
import com.ibank.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    @McpTool(description = "Save Customer")
    public Customer createCustomer(@McpToolParam(description = "The Customer body") Customer customer){
        return customerRepository.save(customer);
    }
    @McpTool(description = "Get Customer By Id")
    public Customer getCustomerById(@McpToolParam(description = "The Customer id") Long id){
        return customerRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Customer not found"));
    }
    @McpTool(description = "Get All Customers")
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }
}

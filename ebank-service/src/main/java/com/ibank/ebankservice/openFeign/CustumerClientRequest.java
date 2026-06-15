package com.ibank.ebankservice.openFeign;

import com.ibank.ebankservice.dto.CustomerDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service", path = "/api/customers")
public interface CustumerClientRequest {
    @GetMapping("/{id}")
    @CircuitBreaker(name = "customerService", fallbackMethod = "getCustomerByIdExcept")
    CustomerDTO getCustomerById(@PathVariable("id") Long id);

    default CustomerDTO getCustomerByIdExcept(Long id, Exception e){
        return new CustomerDTO(id, "Name not found","Email not exist");
    }
}

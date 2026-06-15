package com.ibank.customerservice;

import com.ibank.customerservice.entity.Customer;
import com.ibank.customerservice.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    @Bean
    public CommandLineRunner saveCustomer(CustomerService customerService){
        return args -> {
          customerService.createCustomer(Customer.builder()
                          .name("Ababacar")
                          .email("ababacar@test.com")
                  .build());
            customerService.createCustomer(Customer.builder()
                    .name("Fatou")
                    .email("fatou@test.com")
                    .build());
            customerService.createCustomer(Customer.builder()
                    .name("Khadija")
                    .email("khadija@test.com")
                    .build());

            customerService.createCustomer(Customer.builder()
                    .name("Moussa")
                    .email("moussa@test.com")
                    .build());
        };

    }

}

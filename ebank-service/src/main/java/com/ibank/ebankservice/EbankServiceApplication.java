package com.ibank.ebankservice;

import com.ibank.ebankservice.entity.BankAccount;
import com.ibank.ebankservice.service.BankAccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class EbankServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankServiceApplication.class, args);
    }
    @Bean
    public CommandLineRunner addAccount(BankAccountService bankAccountService){
        return args -> {
            bankAccountService.createBankAccount(BankAccount.builder()
                            .balance(326.2)
                            .type("CURRENT-ACCOUNT")
                            .customerId(1L)
                    .build());

            bankAccountService.createBankAccount(BankAccount.builder()
                    .balance(2365.36)
                    .type("BLOCKED-ACCOUNT")
                    .customerId(1L)
                    .build());

            bankAccountService.createBankAccount(BankAccount.builder()
                    .balance(84.25)
                    .type("CURRENT-ACCOUNT")
                    .customerId(2L)
                    .build());

            bankAccountService.createBankAccount(BankAccount.builder()
                    .balance(3212446.2)
                    .type("CURRENT-ACCOUNT")
                    .customerId(2L)
                    .build());

            bankAccountService.createBankAccount(BankAccount.builder()
                    .balance(788.3)
                    .type("CURRENT-ACCOUNT")
                    .customerId(3L)
                    .build());
        };
    }

}

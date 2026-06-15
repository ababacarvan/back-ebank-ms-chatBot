package com.ibank.ebankservice.controller;

import com.ibank.ebankservice.entity.BankAccount;
import com.ibank.ebankservice.service.BankAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/accounts")
public class BankAccountController {
    private final BankAccountService bankAccountService;
    @GetMapping
    public List<BankAccount> getAllAccount(){
        return bankAccountService.getAllBankAccount();
    }
    @PostMapping
    public BankAccount saveAccount(@RequestBody BankAccount bankAccount){
        try {
            return bankAccountService.createBankAccount(bankAccount);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/{id}")
    public BankAccount getAccountById(@PathVariable String id){
        try {
            return bankAccountService.getAccountById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/customer/{id}")
    public List<BankAccount> getAccountByCustomerId(@PathVariable Long id){
        try {
            return bankAccountService.getAccountByCustomerId(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

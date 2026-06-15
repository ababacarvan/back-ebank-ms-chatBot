package com.ibank.ebankservice.service;

import com.ibank.ebankservice.dto.CustomerDTO;
import com.ibank.ebankservice.entity.BankAccount;
import com.ibank.ebankservice.openFeign.CustumerClientRequest;
import com.ibank.ebankservice.repository.BankAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BankAccountService {
    private final BankAccountRepository bankAccountRepository;
    private final CustumerClientRequest clientRequest;

    @McpTool(description = "Get All Account Bank")
    public List<BankAccount> getAllBankAccount(){
        List<BankAccount> bankAccounts = bankAccountRepository.findAll();
        bankAccounts.forEach(bankAccount -> {
            bankAccount.setCustomerDTO(clientRequest.getCustomerById(bankAccount.getCustomerId()));
        });
        return bankAccounts;
    }
    @McpTool(description = "Save Account Bank")
    public BankAccount createBankAccount(@McpToolParam(description = "The request body bank account") BankAccount bankAccount){
        try {
            CustomerDTO customer = clientRequest.getCustomerById(bankAccount.getCustomerId());
            bankAccount.setId(UUID.randomUUID().toString());
            bankAccount.setCreatedAt(new Date());
            return bankAccountRepository.save(bankAccount);
        } catch (Exception e) {
            throw new RuntimeException("Account not saved!!! "+e.getMessage());
        }
    }
    @McpTool(description = "Get account bank by BankAccount Id")
    public BankAccount getAccountById(@McpToolParam(description = "The bank account id") String id){
        BankAccount bankAccount = bankAccountRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Account Not Found"));
        bankAccount.setCustomerDTO(clientRequest.getCustomerById(bankAccount.getCustomerId()));
        return bankAccount;
    }
    @McpTool(description = "Get accounts bank by customer Id")
    public List<BankAccount> getAccountByCustomerId(@McpToolParam(description = "The customer id") Long id){
        return bankAccountRepository.findByCustomerId(id);
    }
}

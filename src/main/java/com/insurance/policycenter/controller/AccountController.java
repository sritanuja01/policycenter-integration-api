package com.insurance.policycenter.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.insurance.policycenter.request.AccountRequest;
import com.insurance.policycenter.response.AccountResponse;
import com.insurance.policycenter.service.AccountService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController{

    private final AccountService accountService;
    
    public AccountController(AccountService accountService) {
    this.accountService = accountService;
}

    @GetMapping("/{accountId}")
    public AccountResponse getAccountById(@PathVariable("accountId") String accountId) {
        return accountService.getAccountById(accountId);
    }

    @PostMapping("/")
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountRequest accountRequest){
        AccountResponse response = accountService.createAccount(accountRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{accountId}")
    public AccountResponse updateAccountDetails(@PathVariable String accountId,
        @RequestParam String phoneNumber){
        return accountService.updateAccountDetails(accountId,phoneNumber);
    }

    @PutMapping("/{accountId}/deactivate")
    public AccountResponse deactivteAccount(@PathVariable String accountId){
        return accountService.updateStatus(accountId);
    }

}
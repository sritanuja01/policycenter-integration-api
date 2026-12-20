package com.insurance.policycenter.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.insurance.policycenter.request.AccountRequest;
import com.insurance.policycenter.response.AccountResponse;
import com.insurance.policycenter.service.AccountService;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController{

    private final AccountService accountService;
    
    public AccountController(AccountService accountService) {
    this.accountService = accountService;
}

    @GetMapping("/")
    public void getAccountDetails(){
        System.out.println("Hello");
    }

    @PostMapping("/")
    public AccountResponse createAccount(@RequestBody AccountRequest accountRequest){
        return accountService.createAccount(accountRequest);
    }
}
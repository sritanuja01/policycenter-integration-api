package com.insurance.policycenter.service;

import org.springframework.stereotype.Service;
import com.insurance.policycenter.request.AccountRequest;
import com.insurance.policycenter.response.AccountResponse;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AccountService{
    private final AtomicLong accountNumberSequence = new AtomicLong(0);

    public AccountResponse createAccount(AccountRequest accountRequest)
    {
        AccountResponse response = new AccountResponse();
        response.setAccountId(UUID.randomUUID().toString());
        response.setAccountNumber(
            String.format("ACC-%06d", accountNumberSequence.incrementAndGet())
        );
        response.setFirstName(accountRequest.getFirstName());
        response.setLastName(accountRequest.getLastName());
        response.setCustomerType(accountRequest.getCustomerType());
        response.setEmail(accountRequest.getEmail());
        response.setPhoneNumber(accountRequest.getPhoneNumber());
        return response;
    }
    
}
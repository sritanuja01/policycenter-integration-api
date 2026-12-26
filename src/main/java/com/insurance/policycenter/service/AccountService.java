package com.insurance.policycenter.service;

import org.springframework.stereotype.Service;
import com.insurance.policycenter.request.AccountRequest;
import com.insurance.policycenter.response.AccountResponse;
import com.insurance.policycenter.exception.AccountNotFoundException;
import com.insurance.policycenter.exception.DuplicateEmailException;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class AccountService{
    private final AtomicLong accountNumberSequence = new AtomicLong(0);
    private final Map<String, AccountResponse> accounts =
        new ConcurrentHashMap<>();

    public AccountResponse createAccount(AccountRequest accountRequest)
    {
        AccountResponse response = new AccountResponse();
         boolean emailExists = accounts.values()
                .stream()
                .anyMatch(account ->
                account.getEmail().equalsIgnoreCase(accountRequest.getEmail())
                );

        if (emailExists) {
            throw new DuplicateEmailException(
                "An account already exists with email: " + accountRequest.getEmail()
            );
        }
        response.setAccountId(UUID.randomUUID().toString());
        response.setAccountNumber(
            String.format("ACC-%06d", accountNumberSequence.incrementAndGet())
        );
        response.setFirstName(accountRequest.getFirstName());
        response.setLastName(accountRequest.getLastName());
        response.setCustomerType(accountRequest.getCustomerType());
        response.setEmail(accountRequest.getEmail());
        response.setPhoneNumber(accountRequest.getPhoneNumber());
        response.setStatus("ACTIVE");
        accounts.put(response.getAccountId(), response);
        return response;
    }

    public AccountResponse getAccountById(String accountId) {
    AccountResponse response = accounts.get(accountId);

    if (response == null) {
        throw new AccountNotFoundException(
            "Account does not exist: " + accountId
        );
    }

    return response;
}

    public AccountResponse updateAccountDetails(String accountId,String phoneNumber){
        AccountResponse account=getAccountById(accountId);
        if(account.getStatus().equals("ACTIVE"))
        {
        account.setPhoneNumber(phoneNumber);
        return account;
        }
        else{
            throw new RuntimeException("Account is INACTIVE: " + accountId);
        }
    }

    public AccountResponse updateStatus(String accountId) {
    AccountResponse account = getAccountById(accountId);
    account.setStatus("INACTIVE");
    return account;
    }
    
}
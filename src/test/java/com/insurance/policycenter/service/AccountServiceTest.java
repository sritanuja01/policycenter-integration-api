
package com.insurance.policycenter.service;

import com.insurance.policycenter.request.AccountRequest;
import com.insurance.policycenter.response.AccountResponse;
import com.insurance.policycenter.exception.DuplicateEmailException;
import com.insurance.policycenter.exception.AccountNotFoundException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountServiceTest {

    @Test
    void shouldCreateAccountSuccessfully() {

        // Arrange: Prepare the input
        AccountService accountService = new AccountService();

        AccountRequest request = new AccountRequest();
        request.setFirstName("Rahul");
        request.setLastName("Sharma");
        request.setEmail("rahul.test@example.com");
        request.setPhoneNumber("9876543210");
        request.setCustomerType("INDIVIDUAL");

        // Act: Execute the method
        AccountResponse response = accountService.createAccount(request);

        // Assert: Verify the result
        assertNotNull(response.getAccountId());
        assertEquals("Rahul", response.getFirstName());
        assertEquals("rahul.test@example.com", response.getEmail());
        assertEquals("ACTIVE", response.getStatus());
        assertEquals("ACC-000001", response.getAccountNumber());
    }

    @Test
    void shouldRejectDuplicateEmail() {

        AccountService accountService = new AccountService();

        AccountRequest firstRequest = new AccountRequest();
        firstRequest.setFirstName("Rahul");
        firstRequest.setLastName("Sharma");
        firstRequest.setEmail("rahul.test@example.com");

        accountService.createAccount(firstRequest);

        AccountRequest secondRequest = new AccountRequest();
        secondRequest.setFirstName("Another");
        secondRequest.setLastName("Customer");
        secondRequest.setEmail("RAHUL.TEST@example.com");

        assertThrows(
            DuplicateEmailException.class,
            () -> accountService.createAccount(secondRequest)
        );
    }

    @Test
    void shouldcheckexistingAccount(){
        AccountService accountService = new AccountService();
        assertThrows(AccountNotFoundException.class, () -> accountService.getAccountById("non-existing-id"));
    }
}

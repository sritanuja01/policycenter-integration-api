
package com.insurance.policycenter.service;

import com.insurance.policycenter.request.AccountRequest;
import com.insurance.policycenter.response.AccountResponse;
import com.insurance.policycenter.response.PolicyResponse;
import com.insurance.policycenter.request.PolicyRequest;
import com.insurance.policycenter.exception.DuplicateEmailException;
import com.insurance.policycenter.exception.AccountNotFoundException;
import com.insurance.policycenter.exception.PolicyNotFoundException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;

class PolicyServiceTest {

    @Test
    void shouldCreatePolicySuccessfully() {
        // Arrange:
        AccountService accountService = new AccountService();  
        PolicyService policyService = new PolicyService(accountService);
        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setFirstName("Rahul");
        accountRequest.setLastName("Sharma");
        accountRequest.setEmail("rahul.test@example.com");
        accountRequest.setPhoneNumber("9876543210");
        accountRequest.setCustomerType("INDIVIDUAL");
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        assertNotNull(accountResponse.getAccountId());
        PolicyRequest policyRequest = new PolicyRequest();
        policyRequest.setAccountId(accountResponse.getAccountId());
        policyRequest.setProductType("MOTOR");
        policyRequest.setPremium(new BigDecimal("1000.00"));
        policyRequest.setEffectiveDate(LocalDate.now());
        policyRequest.setExpirationDate(LocalDate.now().plusYears(1));

        // Act:
        PolicyResponse policyResponse = policyService.createPolicy(policyRequest);

        // Assert:
        assertNotNull(policyResponse.getPolicyNumber());
        assertEquals("MOTOR", policyResponse.getProductType());
        assertEquals(new BigDecimal("1000.00"), policyResponse.getPremium());
        assertEquals("DRAFT", policyResponse.getStatus());
        assertEquals(accountResponse.getAccountId(), policyResponse.getAccountId());
    }

    @Test
    void shouldRejectPolicyCreationForInactiveAccount() {
        AccountService accountService = new AccountService();
        PolicyService policyService = new PolicyService(accountService);       
        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setFirstName("Inactive");
        accountRequest.setLastName("User");
        accountRequest.setEmail("User@emaple.com");
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        accountService.updateStatus(accountResponse.getAccountId());
        PolicyRequest policyRequest = new PolicyRequest();
        policyRequest.setAccountId(accountResponse.getAccountId());
        policyRequest.setProductType("MOTOR");
        policyRequest.setPremium(new BigDecimal("1000.00"));
        policyRequest.setEffectiveDate(LocalDate.now());
        policyRequest.setExpirationDate(LocalDate.now().plusYears(1));
        assertThrows(
            IllegalStateException.class,
            () -> policyService.createPolicy(policyRequest)
        );
    }

    @Test
    void shouldQuotePolicySuccessfully(){
        AccountService accountService = new AccountService();
        PolicyService policyService = new PolicyService(accountService);
        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setFirstName("Rahul");
        accountRequest.setLastName("Sharma");
        accountRequest.setEmail("rahul.test@example.com");
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        PolicyRequest policyRequest = new PolicyRequest();
        policyRequest.setAccountId(accountResponse.getAccountId());
        policyRequest.setProductType("MOTOR");
        policyRequest.setPremium(new BigDecimal("1000.00"));
        policyRequest.setEffectiveDate(LocalDate.now());
        policyRequest.setExpirationDate(LocalDate.now().plusYears(1));
        PolicyResponse createdPolicy = policyService.createPolicy(policyRequest);
        PolicyResponse policyResponse =policyService.quotePolicy(createdPolicy.getPolicyId());
        assertNotNull(policyResponse.getPolicyNumber());
        assertEquals("MOTOR", policyResponse.getProductType());
        assertEquals(new BigDecimal("1000.00"), policyResponse.getPremium());
        assertEquals("QUOTED", policyResponse.getStatus());
    }

    @Test
    void shouldBindPolicySuccessfully(){
        AccountService accountService = new AccountService();
        PolicyService policyService = new PolicyService(accountService);
        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setFirstName("Rahul");
        accountRequest.setLastName("Sharma");
        accountRequest.setEmail("rahul.test@example.com");
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        PolicyRequest policyRequest = new PolicyRequest();
        policyRequest.setAccountId(accountResponse.getAccountId());
        policyRequest.setProductType("MOTOR");
        policyRequest.setPremium(new BigDecimal("1000.00"));
        policyRequest.setEffectiveDate(LocalDate.now());
        policyRequest.setExpirationDate(LocalDate.now().plusYears(1));
        PolicyResponse createdPolicy = policyService.createPolicy(policyRequest);
        PolicyResponse quotedPolicy = policyService.quotePolicy(createdPolicy.getPolicyId());
        assertEquals("QUOTED", quotedPolicy.getStatus());
        PolicyResponse boundPolicy = policyService.bindPolicy(createdPolicy.getPolicyId());
        assertEquals("BOUND", boundPolicy.getStatus());
    }

    @Test
    void shouldRejectBindingOfDraftPolicy(){
        AccountService accountService = new AccountService();
        PolicyService policyService = new PolicyService(accountService);
        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setFirstName("Rahul");
        accountRequest.setLastName("Sharma");
        accountRequest.setEmail("rahul.test@example.com");
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        PolicyRequest policyRequest = new PolicyRequest();
        policyRequest.setAccountId(accountResponse.getAccountId());
        policyRequest.setProductType("MOTOR");
        policyRequest.setPremium(new BigDecimal("1000.00"));
        policyRequest.setEffectiveDate(LocalDate.now());
        policyRequest.setExpirationDate(LocalDate.now().plusYears(1));
        PolicyResponse createdPolicy = policyService.createPolicy(policyRequest);
        assertThrows(
            IllegalStateException.class,
            () -> policyService.bindPolicy(createdPolicy.getPolicyId())
        );
    }
    
    @Test
    void shouldCancelBoundPolicySuccessfully(){
        AccountService accountService = new AccountService();
        PolicyService policyService = new PolicyService(accountService);
        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setFirstName("Rahul");
        accountRequest.setLastName("Sharma");
        accountRequest.setEmail("rahul.test@example.com");
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        PolicyRequest policyRequest = new PolicyRequest();
        policyRequest.setAccountId(accountResponse.getAccountId());
        policyRequest.setProductType("MOTOR");
        policyRequest.setPremium(new BigDecimal("1000.00"));
        policyRequest.setEffectiveDate(LocalDate.now());
        policyRequest.setExpirationDate(LocalDate.now().plusYears(1));
        PolicyResponse createdPolicy = policyService.createPolicy(policyRequest);
        PolicyResponse quotedPolicy = policyService.quotePolicy(createdPolicy.getPolicyId());
        assertEquals("QUOTED", quotedPolicy.getStatus());
        PolicyResponse boundPolicy = policyService.bindPolicy(createdPolicy.getPolicyId());
        assertEquals("BOUND", boundPolicy.getStatus());
        PolicyResponse cancelledPolicy = policyService.cancelPolicy(boundPolicy.getPolicyId());
        assertEquals("CANCELLED", cancelledPolicy.getStatus());
    }

    @Test
    void shouldRejectCancellationOfDraftPolicy(){
        AccountService accountService = new AccountService();
        PolicyService policyService = new PolicyService(accountService);
        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setFirstName("Rahul");
        accountRequest.setLastName("Sharma");
        accountRequest.setEmail("rahul.test@example.com");
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        PolicyRequest policyRequest = new PolicyRequest();
        policyRequest.setAccountId(accountResponse.getAccountId());
        policyRequest.setProductType("MOTOR");
        policyRequest.setPremium(new BigDecimal("1000.00"));
        policyRequest.setEffectiveDate(LocalDate.now());
        policyRequest.setExpirationDate(LocalDate.now().plusYears(1));
        PolicyResponse createdPolicy = policyService.createPolicy(policyRequest);
        assertThrows(
            IllegalStateException.class,
            () -> policyService.cancelPolicy(createdPolicy.getPolicyId())
        );
    }
}
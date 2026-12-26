
package com.insurance.policycenter.service;

import org.springframework.stereotype.Service;

import com.insurance.policycenter.request.PolicyRequest;
import com.insurance.policycenter.response.PolicyResponse;

import com.insurance.policycenter.exception.PolicyNotFoundException;
import com.insurance.policycenter.response.AccountResponse;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolicyService {

    private final AccountService accountService;

    private final AtomicLong policyNumberSequence =
            new AtomicLong(0);

    private final Map<String, PolicyResponse> policies =
            new ConcurrentHashMap<>();

    public PolicyService(AccountService accountService) {
        this.accountService = accountService;
    }

    public PolicyResponse createPolicy(PolicyRequest policyRequest) {

        // Step 1: Validate account existence
        AccountResponse account =
        accountService.getAccountById(policyRequest.getAccountId());

        if (!account.getStatus().equals("ACTIVE")) {
            throw new IllegalStateException(
                    "Cannot create policy for INACTIVE account: " + policyRequest.getAccountId()
            );
        }

        // Step 2: Validate premium
        if (policyRequest.getPremium() == null ||
                policyRequest.getPremium().compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Premium must be greater than zero."
            );
        }

        // Step 3: Validate policy dates
        if (policyRequest.getEffectiveDate() == null ||
                policyRequest.getExpirationDate() == null ||
                !policyRequest.getEffectiveDate()
                        .isBefore(policyRequest.getExpirationDate())) {

            throw new IllegalArgumentException(
                    "Effective date must be before expiration date."
            );
        }

        // Step 4: Create policy response
        PolicyResponse response = new PolicyResponse();

        // Step 5: Generate policy identifiers
        response.setPolicyId(UUID.randomUUID().toString());

        response.setPolicyNumber(
                String.format(
                        "POL-%06d",
                        policyNumberSequence.incrementAndGet()
                )
        );

        // Step 6: Copy request details into response
        response.setAccountId(policyRequest.getAccountId());
        response.setProductType(policyRequest.getProductType());
        response.setPremium(policyRequest.getPremium());
        response.setEffectiveDate(policyRequest.getEffectiveDate());
        response.setExpirationDate(policyRequest.getExpirationDate());

        // Step 7: Set initial policy status
        response.setStatus("DRAFT");

        // Step 8: Store policy in memory
        policies.put(response.getPolicyId(), response);

        // Step 9: Return created policy
        return response;
    }

    public PolicyResponse getPolicyById(String policyId) {

    PolicyResponse response = policies.get(policyId);

    if (response == null) {
        throw new PolicyNotFoundException(
            "Policy does not exist: " + policyId
        );
    }
    return response;
}

public List<PolicyResponse> getPoliciesByAccountId(String accountId) {
    // First, verify that the account exists
    accountService.getAccountById(accountId);

    // Find all policies belonging to this account
    return policies.values()
            .stream()
            .filter(policy -> policy.getAccountId().equals(accountId))
            .toList();
}

    public PolicyResponse quotePolicy(String policyId){
        PolicyResponse policy = getPolicyById(policyId);
        if(policy.getStatus().equals("DRAFT")){
            policy.setStatus("QUOTED");
        }
        else{
            throw new IllegalStateException("Policy is not in DRAFT : " + policyId);
        }
        return policy;
    }

    public PolicyResponse bindPolicy(String policyId){
        PolicyResponse policy = getPolicyById(policyId);
        if(policy.getStatus().equals("QUOTED")){
            policy.setStatus("BOUND");
        }
        else{
            throw new IllegalStateException("Policy is not in QUOTED : " + policyId);
        }
        return policy;
    }

    public PolicyResponse cancelPolicy(String policyId){
        PolicyResponse policy = getPolicyById(policyId);
        if(policy.getStatus().equals("BOUND")){
            policy.setStatus("CANCELLED");
        }
        else{
            throw new IllegalStateException("Policy is not in BOUND : " + policyId);
        }
        return policy;
    }
}

package com.insurance.policycenter.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.insurance.policycenter.request.PolicyRequest;
import com.insurance.policycenter.response.PolicyResponse;
import com.insurance.policycenter.service.PolicyService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class PolicyController{

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping("/policies")
    public ResponseEntity<PolicyResponse> createPolicy(@Valid @RequestBody PolicyRequest policyRequest) {
        PolicyResponse response = policyService.createPolicy(policyRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/policies/{policyId}")
    public PolicyResponse getPolicyById(@PathVariable("policyId") String policyId) {
        return policyService.getPolicyById(policyId);
    }

    @GetMapping("/accounts/{accountId}/policies")
    public ResponseEntity<List<PolicyResponse>> getPoliciesByAccountId(@PathVariable("accountId") String accountId) {
        List<PolicyResponse> policies = policyService.getPoliciesByAccountId(accountId);
        return ResponseEntity.ok(policies); 
    }

    @PutMapping("/policies/{policyId}/quote")
    public PolicyResponse quotePolicy(@PathVariable("policyId") String policyId) {
        return policyService.quotePolicy(policyId);
    }

    @PutMapping("/policies/{policyId}/bind")
    public PolicyResponse bindPolicy(@PathVariable("policyId") String policyId) {
        return policyService.bindPolicy(policyId);
    }

    @PutMapping("/policies/{policyId}/cancel")
    public PolicyResponse cancelPolicy(@PathVariable("policyId") String policyId) {
        return policyService.cancelPolicy(policyId);
    }

}
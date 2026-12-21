package com.insurance.policycenter.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public class AccountResponse {
    
    private String accountId;
    private String accountNumber;
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    private String customerType;
    @Email
    private String email;
    private String phoneNumber;
    private String status;

    // Getters

    public String getAccountId() {
        return accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCustomerType() {
        return customerType;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getStatus() {
        return status;
    }

    // Setters

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

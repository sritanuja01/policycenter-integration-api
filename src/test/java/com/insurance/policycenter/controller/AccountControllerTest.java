package com.insurance.policycenter.controller;

import com.insurance.policycenter.service.AccountService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.insurance.policycenter.request.AccountRequest;
import com.insurance.policycenter.response.AccountResponse;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccountService accountService;

    @Test
void shouldCreateAccountSuccessfully() throws Exception {

    // Arrange
    AccountResponse response = new AccountResponse();
    response.setAccountId("ACC-ID-001");
    response.setAccountNumber("ACC-000001");
    response.setFirstName("Rahul");
    response.setLastName("Sharma");
    response.setEmail("rahul.test@example.com");
    response.setStatus("ACTIVE");

    when(accountService.createAccount(
        org.mockito.ArgumentMatchers.any(AccountRequest.class)
    )).thenReturn(response);

    // Act and Assert
    mockMvc.perform(
        MockMvcRequestBuilders.post("/api/v1/accounts/")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                {
                    "firstName": "Rahul",
                    "lastName": "Sharma",
                    "email": "rahul.test@example.com"
                }
                """)
    )
    .andExpect(status().isCreated())
    .andExpect(jsonPath("$.accountId").value("ACC-ID-001"))
    .andExpect(jsonPath("$.firstName").value("Rahul"))
    .andExpect(jsonPath("$.status").value("ACTIVE"));
}

}
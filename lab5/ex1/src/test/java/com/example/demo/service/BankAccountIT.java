package com.example.demo.service;

import com.example.demo.repository.BankAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BankAccountIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BankAccountRepository accountRepository;

    @BeforeEach
    void clearDatabase() {
        accountRepository.deleteAll();
    }

    @Test
    void shouldCreateAndGetAccount() throws Exception {
        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "accountNumber": "ACC100",
                                  "initialBalance": 100.00,
                                  "holderName": "Jane Doe",
                                  "holderEmail": "jane@example.com"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNumber").value("ACC100"))
                .andExpect(jsonPath("$.balance").value(100.00))
                .andExpect(jsonPath("$.holderName").value("Jane Doe"));

        mockMvc.perform(get("/api/accounts/ACC100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value("ACC100"))
                .andExpect(jsonPath("$.balance").value(100.00));
    }

    @Test
    void shouldTopUpAccount() throws Exception {
        createAccount("ACC200", "200.00");

        mockMvc.perform(post("/api/accounts/ACC200/topup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "amount": 75.50
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(275.50))
                .andExpect(jsonPath("$.transactions[0].type").value("TOPUP"));
    }

    @Test
    void shouldRejectDrawdownAboveBalance() throws Exception {
        createAccount("ACC300", "50.00");

        mockMvc.perform(post("/api/accounts/ACC300/drawdown")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "amount": 75.00
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Insufficient balance for drawdown"));
    }

    private void createAccount(String accountNumber, String balance) throws Exception {
        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("""
                                {
                                  "accountNumber": "%s",
                                  "initialBalance": %s,
                                  "holderName": "Integration User",
                                  "holderEmail": "%s@example.com"
                                }
                                """, accountNumber, balance, accountNumber.toLowerCase())))
                .andExpect(status().isCreated());
    }

}

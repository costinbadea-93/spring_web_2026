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

}

package com.example.demo.service;

import com.example.demo.dto.AccountResponse;
import com.example.demo.dto.CreateAccountRequest;
import com.example.demo.model.AccountHolder;
import com.example.demo.model.BankAccount;
import com.example.demo.repository.BankAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BankAccountServiceTest {

    @Mock
    private BankAccountRepository accountRepository;

    private BankAccountService bankAccountService;

    @BeforeEach
    void setUp() {
        bankAccountService = new BankAccountService(accountRepository);
    }

    @Test
    void createAccountShouldSaveAndReturnAccount() {
        CreateAccountRequest request = new CreateAccountRequest();
        request.setAccountNumber("ACC100");
        request.setInitialBalance(new BigDecimal("100.00"));
        request.setHolderName("Jane Doe");
        request.setHolderEmail("jane@example.com");

        BankAccount account = buildAccount("100.00");

        when(accountRepository.existsByAccountNumber("ACC100")).thenReturn(false);
        when(accountRepository.save(any(BankAccount.class))).thenReturn(account);

        AccountResponse response = bankAccountService.createAccount(request);

        assertEquals("ACC100", response.getAccountNumber());
        assertEquals(new BigDecimal("100.00"), response.getBalance());
        assertEquals("Jane Doe", response.getHolderName());
        verify(accountRepository).save(any(BankAccount.class));
    }

    private BankAccount buildAccount(String balance) {
        return BankAccount.builder()
                .id(1L)
                .accountNumber("ACC100")
                .balance(new BigDecimal(balance))
                .accountHolder(AccountHolder.builder()
                        .id(1L)
                        .fullName("Jane Doe")
                        .email("jane@example.com")
                        .build())
                .build();
    }

}

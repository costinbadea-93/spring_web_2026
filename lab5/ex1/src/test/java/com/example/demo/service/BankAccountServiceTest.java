package com.example.demo.service;

import com.example.demo.dto.AccountResponse;
import com.example.demo.dto.CreateAccountRequest;
import com.example.demo.dto.TransactionRequest;
import com.example.demo.model.AccountHolder;
import com.example.demo.model.BankAccount;
import com.example.demo.repository.BankAccountRepository;
import com.example.demo.utils.InsufficientFundsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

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

        // Arrange
        CreateAccountRequest request = new CreateAccountRequest();
        request.setAccountNumber("ACC100");
        request.setInitialBalance(new BigDecimal("100.00"));
        request.setHolderName("Jane Doe");
        request.setHolderEmail("jane@example.com");

        BankAccount account = buildAccount("100.00");

        when(accountRepository.existsByAccountNumber("ACC100")).thenReturn(false);
        when(accountRepository.save(any(BankAccount.class))).thenReturn(account);

        // Act
        AccountResponse response = bankAccountService.createAccount(request);


        // Assert
        assertEquals("ACC100", response.getAccountNumber());
        assertEquals(new BigDecimal("100.00"), response.getBalance());
        assertEquals("Jane Doe", response.getHolderName());
        verify(accountRepository).save(any(BankAccount.class));
    }


    @Test
    void topUpShouldIncreaseBalance() {
        BankAccount account = buildAccount("250.00");
        TransactionRequest request = new TransactionRequest();
        request.setAmount(new BigDecimal("50.00"));

        when(accountRepository.findByAccountNumber("ACC100")).thenReturn(Optional.of(account));
        when(accountRepository.save(account)).thenReturn(account);

        AccountResponse response = bankAccountService.topUp("ACC100", request);

        assertEquals(new BigDecimal("300.00"), response.getBalance());
        verify(accountRepository).save(account);
    }


    @Test
    void drawdownShouldRejectInsufficientBalance() {
        BankAccount account = buildAccount("25.00");
        TransactionRequest request = new TransactionRequest();
        request.setAmount(new BigDecimal("50.00"));

        when(accountRepository.findByAccountNumber("ACC100")).thenReturn(Optional.of(account));

        assertThrows(InsufficientFundsException.class,
                () -> bankAccountService.drawdown("ACC100", request));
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

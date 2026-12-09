package com.example.demo.service;

import com.example.demo.dto.AccountResponse;
import com.example.demo.dto.CreateAccountRequest;
import com.example.demo.dto.TransactionRequest;
import com.example.demo.model.AccountHolder;
import com.example.demo.model.BankAccount;
import com.example.demo.model.Transaction;
import com.example.demo.model.TransactionType;
import com.example.demo.repository.BankAccountRepository;
import com.example.demo.utils.InsufficientFundsException;
import com.example.demo.utils.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BankAccountService {

    private final BankAccountRepository accountRepository;

    @Transactional
    public AccountResponse createAccount(CreateAccountRequest request) {
        if (accountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new IllegalArgumentException("Account number already exists");
        }

        AccountHolder holder = AccountHolder.builder()
                .fullName(request.getHolderName())
                .email(request.getHolderEmail())
                .build();

        BankAccount account = BankAccount.builder()
                .accountNumber(request.getAccountNumber())
                .balance(request.getInitialBalance())
                .accountHolder(holder)
                .build();

        BankAccount saved = accountRepository.save(account);
        return mapToResponse(saved);
    }

    private BankAccount getAccountOrThrow(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Bank account not found: " + accountNumber));
    }

    @Transactional
    public AccountResponse topUp(String accountNumber, TransactionRequest request) {
        BankAccount account = getAccountOrThrow(accountNumber);

        account.setBalance(account.getBalance().add(request.getAmount()));

        Transaction tx = Transaction.builder()
                .type(TransactionType.TOPUP)
                .amount(request.getAmount())
                .timestamp(LocalDateTime.now())
                .build();

        account.addTransaction(tx);
        return mapToResponse(accountRepository.save(account));
    }

    @Transactional
    public AccountResponse drawdown(String accountNumber, TransactionRequest request) {
        BankAccount account = getAccountOrThrow(accountNumber);

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientFundsException("Insufficient balance for drawdown");
        }

        account.setBalance(account.getBalance().subtract(request.getAmount()));

        Transaction tx = Transaction.builder()
                .type(TransactionType.DRAWDOWN)
                .amount(request.getAmount())
                .timestamp(LocalDateTime.now())
                .build();

        account.addTransaction(tx);
        return mapToResponse(accountRepository.save(account));
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccount(String accountNumber) {
        return mapToResponse(getAccountOrThrow(accountNumber));
    }



    private AccountResponse mapToResponse(BankAccount account) {
        return AccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .holderName(account.getAccountHolder().getFullName())
                .holderEmail(account.getAccountHolder().getEmail())
                .transactions(account.getTransactions().stream()
                        .map(tx -> AccountResponse.TransactionDto.builder()
                                .id(tx.getId())
                                .type(tx.getType())
                                .amount(tx.getAmount())
                                .timestamp(tx.getTimestamp())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}

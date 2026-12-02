package org.example.ex1.service;

import lombok.RequiredArgsConstructor;
import org.example.ex1.dto.AccountResponse;
import org.example.ex1.dto.CreateBankAccountRequest;
import org.example.ex1.dto.TransactionDto;
import org.example.ex1.model.AccountHolder;
import org.example.ex1.model.BankAccount;
import org.example.ex1.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BankAccountService {

    private final BankAccountRepository bankAccountRepository;

    public AccountResponse createAccount(CreateBankAccountRequest createBankAccountRequest){
        if(bankAccountRepository.existsByAccountNumber(createBankAccountRequest.getAccountNumber())){
            throw new IllegalArgumentException("Account number already exists");
        }

        BankAccount bankAccount = BankAccount.builder()
                .accountNumber(createBankAccountRequest.getAccountNumber())
                .balance(createBankAccountRequest.getInitialBalance())
                .build();

        AccountHolder accountHolder = AccountHolder.builder()
                .fullName(createBankAccountRequest.getHolderName())
                .email(createBankAccountRequest.getHolderEmail())
                .build();

        bankAccount.setAccountHolder(accountHolder);
        BankAccount savedAccount = bankAccountRepository.save(bankAccount);
        return mapToResponse(savedAccount);


    }

    private AccountResponse mapToResponse(BankAccount savedAccount) {
        return AccountResponse.builder()
                .id(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .balance(savedAccount.getBalance())
                .transactions(savedAccount.getTransactions()
                        .stream()
                        .map(
                        transaction ->  TransactionDto.builder()
                                .id(transaction.getId())
                                .type(transaction.getType())
                                .amount(transaction.getAmount())
                                .timestamp(transaction.getDateTime().toString())
                                .build()
                ).toList())
                .build();
    }
}

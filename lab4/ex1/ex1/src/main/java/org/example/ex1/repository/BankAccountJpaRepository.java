package org.example.ex1.repository;

import org.example.ex1.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

// JPQL ->
public interface BankAccountJpaRepository extends JpaRepository<BankAccount, Integer> {

    BankAccount findByAccountNumber(String accountNumber);

    //ACID -> ATOMIC, CONSISTENT, ISOLATED, DURABLE

    @Modifying
    @Transactional
    @Query("UPDATE BankAccount account SET account.accountBalance = :newBalance WHERE account.accountNumber = :accountNumber")
    int updateBalance(@Param("accountNumber") String accountNumber,
                      @Param("newBalance") double newBalance);

    @Modifying
    @Transactional
    @Query(value = "UPDATE BANK_ACCOUNT SET account_balance = :newBalance WHERE account_number = :accountNumber",
            nativeQuery = true)
    int updateBalanceNative(@Param("accountNumber") String accountNumber,
                            @Param("newBalance") double newBalance);
}

package org.example.ex1.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "BANK_ACCOUNT")
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "account_number", length = 100)
    @NotNull(message = "Account number cannot be null")
    @NotEmpty(message = "Account number cannot be empty")
    private String accountNumber;

    @Column(name = "account_owner_name", length = 100)
    private String accountOwnerName;

    @Column(name = "account_balance")
    private double accountBalance;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private BankUser user;
}

package org.example.ex1.model;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "bank_accounts")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class BankAccount {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String accountNumber;
    @Column(nullable = false)
    private BigDecimal balance;

    @OneToOne(cascade = CascadeType.ALL)
    private AccountHolder accountHolder;

    @OneToMany(mappedBy = "bankAccount",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Transaction> transactions;
}

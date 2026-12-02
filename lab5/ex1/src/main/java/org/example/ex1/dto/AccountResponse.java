package org.example.ex1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AccountResponse {
    private Long id;
    private String accountNumber;
    private String holderName;
    private String holderEmail;
    private BigDecimal balance;

    private List<TransactionDto> transactions;


}



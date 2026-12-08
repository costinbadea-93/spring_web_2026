package com.example.demo.dto;

import com.example.demo.model.TransactionType;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class AccountResponse {
    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private String holderName;
    private String holderEmail;
    private List<TransactionDto> transactions;

    @Data
    @Builder
    public static class TransactionDto {
        private Long id;
        private TransactionType type;
        private BigDecimal amount;
        private LocalDateTime timestamp;
    }
}

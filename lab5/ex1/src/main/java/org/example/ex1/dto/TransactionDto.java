package org.example.ex1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TransactionDto {
        private Long id;
        private String type;
        private BigDecimal amount;
        private String timestamp;
}

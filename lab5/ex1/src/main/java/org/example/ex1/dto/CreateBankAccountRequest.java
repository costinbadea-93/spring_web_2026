package org.example.ex1.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateBankAccountRequest {
    @NotBlank(message = "Account number is required")
    @Size(min = 2, max = 10, message = "Account number must be between 2 and 10 characters long")
    private String accountNumber;

    @NotNull(message = "Initial balance is required")
    @PositiveOrZero(message = "Initial balance must be zero or positive")
    private BigDecimal initialBalance;

    @NotBlank(message = "Holder name is required")
    private String holderName;

    @NotBlank(message = "Holder email is required")
    @Email(message = "Holder email must be a valid email address")
    private String holderEmail;
}

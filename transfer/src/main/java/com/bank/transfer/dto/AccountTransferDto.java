package com.bank.transfer.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

import static com.bank.transfer.util.ValidationConstants.PURPOSE_MAX_LENGTH;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class AccountTransferDto {

    @Null
    private Long id;

    @NotNull
    @Positive
    private Long accountNumber;

    @NotNull
    @Positive
    private BigDecimal amount;

    @Size(max = PURPOSE_MAX_LENGTH)
    private String purpose;

    @NotNull
    @Positive
    private Long accountDetailsId;
}

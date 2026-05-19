package com.bank.transfer.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AccountDetailsDto {
    private Long accountDetailsId;
    private Long accountNumber;
    private Long cardNumber;
    private Long phoneNumber;
    private BigDecimal balance;
}

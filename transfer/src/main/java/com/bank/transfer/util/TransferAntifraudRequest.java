package com.bank.transfer.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TransferAntifraudRequest {
    private Long id;
    private Long senderAccountDetailsId;
    private Long recipientId; // cardNumber, phoneNumber или accountNumber
    private BigDecimal amount;
    private TransferEventType transferType;
}

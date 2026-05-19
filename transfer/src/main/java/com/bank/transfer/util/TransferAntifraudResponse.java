package com.bank.transfer.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TransferAntifraudResponse {
    private Long id;
    private TransferEventType transferType;
    private boolean approved;
    private boolean isSuspicious;
    private boolean isBlocked;
    private String reason;
}

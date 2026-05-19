package com.bank.transfer.service;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.util.TransferEventType;

import java.math.BigDecimal;

public interface TransferService {
    void processAccountTransfer(AccountTransferDto dto);
    void processCardTransfer(CardTransferDto dto);
    void processPhoneTransfer(PhoneTransferDto dto);
    void finalizeTransfer(Long id, TransferEventType transferType, boolean antifraudPassed);
    void processAccountFinalization(Long id);
    void processCardFinalization(Long id);
    void processPhoneFinalization(Long id);
    void handleTransferLogic(Long accountDetailsId, Long recipientId, BigDecimal amount, Long transferId,
                             TransferEventType type);
}

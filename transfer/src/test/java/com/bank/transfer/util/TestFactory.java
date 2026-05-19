package com.bank.transfer.util;

import com.bank.transfer.dto.AccountDetailsDto;
import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.model.AccountTransfer;
import com.bank.transfer.model.Audit;
import com.bank.transfer.model.CardTransfer;
import com.bank.transfer.model.PhoneTransfer;

import java.math.BigDecimal;

public class TestFactory {
    public static Audit createTestAudit(Long id) {
        Audit audit = new Audit();
        audit.setId(id);
        return audit;
    }

    public static AuditDto createTestAuditDto() {
        return new AuditDto();
    }

    public static DummyPayload createTestPayload(String data) {
        return new DummyPayload(data);
    }

    public record DummyPayload(String value) {
    }

    public static AccountTransferDto createAccountTransferDto() {
        return new AccountTransferDto(
                DataClassTest.TEST_ID,
                DataClassTest.TEST_RECIPIENT_ID,
                DataClassTest.TEST_TRANSFER_AMOUNT,
                DataClassTest.TEST_PURPOSE,
                DataClassTest.TEST_ACCOUNT_ID
        );
    }

    public static CardTransferDto createCardTransferDto() {
        return new CardTransferDto(
                DataClassTest.TEST_ID,
                DataClassTest.TEST_RECIPIENT_ID,
                DataClassTest.TEST_TRANSFER_AMOUNT,
                DataClassTest.TEST_PURPOSE,
                DataClassTest.TEST_ACCOUNT_ID
        );
    }

    public static PhoneTransferDto createPhoneTransferDto() {
        return new PhoneTransferDto(
                DataClassTest.TEST_ID,
                DataClassTest.TEST_RECIPIENT_ID,
                DataClassTest.TEST_TRANSFER_AMOUNT,
                DataClassTest.TEST_PURPOSE,
                DataClassTest.TEST_ACCOUNT_ID
        );
    }

    public static AccountTransfer createAccountTransfer(Long id) {
        AccountTransfer transfer = new AccountTransfer();
        transfer.setId(id);
        return transfer;
    }

    public static CardTransfer createCardTransfer(Long id) {
        CardTransfer transfer = new CardTransfer();
        transfer.setId(id);
        return transfer;
    }

    public static PhoneTransfer createPhoneTransfer(Long id) {
        PhoneTransfer transfer = new PhoneTransfer();
        transfer.setId(id);
        return transfer;
    }

    public static AccountDetailsDto createAccountDetailsDto(Long id, BigDecimal balance) {
        return new AccountDetailsDto(
                id,
                DataClassTest.TEST_ACCOUNT_ID,
                DataClassTest.TEST_CLIENT_ID,
                DataClassTest.TEST_BANK_ID,
                balance
        );
    }
}

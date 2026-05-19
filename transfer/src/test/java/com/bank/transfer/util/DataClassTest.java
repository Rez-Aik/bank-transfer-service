package com.bank.transfer.util;

import com.bank.transfer.dto.AccountDetailsDto;

import java.math.BigDecimal;

public class DataClassTest {
    public static final Long TEST_TRANSFER_ID = 1L;
    public static final Long ANTIFRAUD_RESPONSE_ID = 123L;
    public static final AccountDetailsDto ACCOUNT_DETAILS_DTO = new AccountDetailsDto(
            1L,
            100L,
            100L,
            100L,
            BigDecimal.valueOf(1000));

    public static final TransferAntifraudRequest TRANSFER_ANTIFRAUD_REQUEST = new TransferAntifraudRequest(
            123L,
            1L,
            1234L,
            BigDecimal.valueOf(500L),
            TransferEventType.ACCOUNT_TRANSFER);

    public static final Long TEST_ID = 1L;
    public static final Long NON_EXISTENT_AUDIT_ID = 999L;
    public static final String TEST_CREATE_OPERATION_TYPE = "CREATE";
    public static final String TEST_UPDATE_OPERATION_TYPE = "UPDATE";
    public static final String TEST_PAYLOAD_DATA = "data";
    public static final String TEST_NEW_PAYLOAD_DATA = "new";
    public static final String TEST_INVALID_PAYLOAD_DATA = "x";
    public static final int SINGLE_AUDIT_EXPECTED_SIZE = 1;
    public static final Long TEST_ACCOUNT_ID = 100L;
    public static final Long TEST_CLIENT_ID = 100L;
    public static final Long TEST_BANK_ID = 100L;
    public static final Long TEST_RECIPIENT_ID = 200L;
    public static final BigDecimal TEST_AMOUNT = BigDecimal.valueOf(1000);
    public static final BigDecimal TEST_TRANSFER_AMOUNT = BigDecimal.valueOf(100);
    public static final String TEST_PURPOSE = "Test transfer purpose";
    public static final String AUDIT_SUCCESS = "SUCCESS";
    public static final String AUDIT_REJECTED = "REJECTED_ANTIFRAUD";
}

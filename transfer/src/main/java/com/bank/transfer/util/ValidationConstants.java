package com.bank.transfer.util;

public class ValidationConstants {
    public static final int PURPOSE_MAX_LENGTH = 255;

    public static final String SYSTEM_USER = "system";

    public static final String OPERATION_FAILED_RECIPIENT = "FAILED_RECIPIENT_NOT_FOUND";
    public static final String OPERATION_FAILED_FUNDS = "FAILED_INSUFFICIENT_FUNDS";
    public static final String OPERATION_SUCCESS = "SUCCESS";
    public static final String FINALIZE_TRANSFER = "finalizeTransfer";

    private ValidationConstants() {
    }
}

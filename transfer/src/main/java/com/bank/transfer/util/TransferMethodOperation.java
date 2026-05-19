package com.bank.transfer.util;

public enum TransferMethodOperation {
    PROCESS_ACCOUNT("processAccountTransfer", "ACCOUNT_INITIATED"),
    PROCESS_CARD("processCardTransfer", "CARD_INITIATED"),
    PROCESS_PHONE("processPhoneTransfer", "PHONE_INITIATED");

    private final String methodName;
    private final String operation;

    TransferMethodOperation(String methodName, String operation) {
        this.methodName = methodName;
        this.operation = operation;
    }

    public String getMethodName() {
        return methodName;
    }

    public String getOperation() {
        return operation;
    }
}

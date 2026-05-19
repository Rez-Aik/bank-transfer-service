package com.bank.transfer.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class KafkaTopics {
    public static final String ACCOUNT_TRANSFER = "transfer.account.in";
    public static final String CARD_TRANSFER = "transfer.card.in";
    public static final String PHONE_TRANSFER = "transfer.phone.in";
    public static final String ANTIFRAUD_REQUEST = "transfer.antifraud.request";
    public static final String ANTIFRAUD_RESULT = "transfer.antifraud.result";
    public static final String AUDIT_OUT = "transfer.history.out";
    public static final String AUDIT_IN = "transfer.history.in";
    public static final String ACCOUNT_DETAILS_SYNC = "account.details.sync";
    public static final String ACCOUNT_DETAILS_RESULT = "transfer.account.result";
}

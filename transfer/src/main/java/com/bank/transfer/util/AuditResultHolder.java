package com.bank.transfer.util;

public class AuditResultHolder {

    private static final ThreadLocal<String> RESULT = new ThreadLocal<>();

    private AuditResultHolder() {
    }

    public static void set(String result) {
        RESULT.set(result);
    }

    public static String get() {
        return RESULT.get();
    }

    public static void clear() {
        RESULT.remove();
    }
}

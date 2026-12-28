package com.smartcare.smartcare.entity;

public enum PaymentMethod {
    CASH("Cash"),
    CREDIT_CARD("Credit Card"),
    BANK_TRANSFER("Bank Transfer");

    private final String dbValue;

    PaymentMethod(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static PaymentMethod fromDbValue(String dbValue) {
        for (PaymentMethod m : values()) {
            if (m.dbValue.equalsIgnoreCase(dbValue)) return m;
        }
        throw new IllegalArgumentException("Unknown payment_method: " + dbValue);
    }
}

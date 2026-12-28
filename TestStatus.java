package com.smartcare.smartcare.entity;

public enum TestStatus {
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed");

    private final String dbValue;

    TestStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static TestStatus fromDbValue(String dbValue) {
        for (TestStatus s : values()) {
            if (s.dbValue.equalsIgnoreCase(dbValue)) return s;
        }
        throw new IllegalArgumentException("Unknown test_status: " + dbValue);
    }
}

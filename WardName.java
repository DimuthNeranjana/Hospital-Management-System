package com.smartcare.smartcare.entity;

public enum WardName {
    ICU("ICU"),
    GENERAL_WARD("General Ward"),
    PRIVATE_ROOM("Private Room");

    private final String dbValue;

    WardName(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static WardName fromDbValue(String dbValue) {
        for (WardName w : values()) {
            if (w.dbValue.equalsIgnoreCase(dbValue)) return w;
        }
        throw new IllegalArgumentException("Unknown ward_name: " + dbValue);
    }
}

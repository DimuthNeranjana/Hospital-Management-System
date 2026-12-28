package com.smartcare.smartcare.entity;

public class Staff extends Person {

    private Long staffId;
    private String role;

    public Staff() {
    }

    public Staff(Long staffId, String name, String role) {
        this.staffId = staffId;
        setName(name);
        this.role = role;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void updateDetails() {
    }

    public String getRoleName() {
        return role;
    }
}


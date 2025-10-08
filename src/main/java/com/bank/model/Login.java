package com.bank.model;

public class Login {
    Long mobileNumber;
    String password;

    public Login(java.lang.Long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Login(java.lang.Long mobileNumber, java.lang.String password) {
        this.mobileNumber = mobileNumber;
        this.password = password;
    }

    public Long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(Long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

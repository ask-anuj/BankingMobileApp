package com.bank.model;

public class DigitalAccount {
    String digitalBankId;;
    Long mobileNumber;
    Long accountNumber;
    String accountType;

    public DigitalAccount(String digitalBankId) {
        this.digitalBankId = digitalBankId;
    }

    public DigitalAccount(String digitalBankId, Long mobileNumber, Long accountNumber, String accountType) {
        this.digitalBankId = digitalBankId;
        this.mobileNumber = mobileNumber;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
    }

    public String getDigitalBankId() {
        return digitalBankId;
    }

    public void setDigitalBankId(String digitalBankId) {
        this.digitalBankId = digitalBankId;
    }

    public Long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(Long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}

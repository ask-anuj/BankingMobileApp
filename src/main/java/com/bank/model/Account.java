package com.bank.model;

import java.time.LocalDate;

public class Account {
    Long accountNumber;
    String bankName;
    Double balance;
    String accountType;
    LocalDate openingDate;
    Long mobileNumber;

    public Account(java.lang.Long accountNumber, java.lang.String password, java.lang.Double balance, java.lang.String accountType, LocalDate openingDate, java.lang.Long mobileNumber) {
        this.accountNumber = accountNumber;
        this.bankName = bankName;
        this.balance = balance;
        this.accountType = accountType;
        this.openingDate = openingDate;
        this.mobileNumber = mobileNumber;
    }

    public Account(java.lang.Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getbankName() {
        return bankName;
    }

    public void setbankName(String password) {
        this.bankName = password;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public Long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(Long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}

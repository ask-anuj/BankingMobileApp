package com.bank.validator;

import com.bank.model.Account;

public class AccountValidator {
    public static void validate(Account account) throws Exception{
        String accNum = String.valueOf(account.getAccountNumber());
        if (!accNum.matches("\\d{11,16}")){
            throw new Exception("Account number must be between 11 to 16 digits.");
        }
        if (!account.getbankName().matches("[a-zA-Z]+")){
            throw new Exception("Bank name must contain only alphabets.");
        }
    }
}

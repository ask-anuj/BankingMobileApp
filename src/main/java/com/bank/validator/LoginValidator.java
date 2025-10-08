package com.bank.validator;

import com.bank.exception.BankException;
import com.bank.model.Login;

public class LoginValidator {
    public static void validate(Login login) throws Exception
    {
        String mobile = String.valueOf(login.getMobileNumber());
        String password = login.getPassword();

        if (mobile.length() != 10 || mobile.chars().distinct().count() == 1) {
            throw new BankException("Invalid mobile number. Must be 10 digits and nit all the same digit.");
        }

        if (!password.matches("(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$") || password.length() < 8 || password.length() > 20) {
            throw new BankException("Invalid password. Must be 8-20 characters long and include at least one digit, one uppercase letter, one lowercase letter, and one special character.");
        }
    }
}

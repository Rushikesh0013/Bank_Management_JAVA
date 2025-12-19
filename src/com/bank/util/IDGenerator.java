package com.bank.util;

import com.bank.constants.AccountType;

import java.util.Stack;
import java.util.UUID;

public class IDGenerator {
    static int CurrentAccountNumber = 0;
    static int SavingAccountNumber = 0;

    public String generateAccountNumber(AccountType accountType) {
        if (accountType == AccountType.CURRENT) {
            CurrentAccountNumber++;
            return CurrentAccountNumber + "CURR";

        } else {
            SavingAccountNumber++;
            return SavingAccountNumber + "SAV ";

        }
    }
    public String generateUserID(){
        return UUID.randomUUID().toString();

    }
}

package com.bank.model;

import com.bank.constants.AccountType;

public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 10000.0;

    private SavingsAccount(User user, double balance) {
        super(user, balance, AccountType.SAVING);
    }

    public double getMinBalance() {
        return MIN_BALANCE;
    }
}

package com.bank.app;

import com.bank.constants.AccountType;
import com.bank.model.Account;
import com.bank.model.SavingsAccount;
import com.bank.model.User;
import com.bank.service.BankService;
import com.bank.service.BankServiceImpl;

import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {

        BankService x = new BankServiceImpl();
        BankService y = new BankServiceImpl();
        y.AccountCreation();
        x.AccountCreation();

    }
}


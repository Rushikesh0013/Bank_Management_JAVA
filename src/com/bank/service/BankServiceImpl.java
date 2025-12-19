package com.bank.service;

import com.bank.constants.AccountType;
import com.bank.model.Account;
import com.bank.model.User;
import com.bank.repository.BankRepository;

import java.time.LocalDateTime;
import java.util.Scanner;

public class BankServiceImpl implements BankService {


    @Override
    public void AccountCreation() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name : ");
        String name = sc.nextLine();
        System.out.print(" \n Enter the Mobile number: ");
        String mob = sc.nextLine();
        System.out.print(" \n Enter the Email id : ");
        String email_id = sc.nextLine();
        System.out.print(" \n Enter the Address : ");
        String address = sc.nextLine();
        System.out.println("Enter account type ");
        System.out.println("Enter  1 for Savings Account ");
        System.out.println("Enter 2 for Current Account : ");
        int x = sc.nextInt();
        AccountType y = null;
        int demo = 1;
        while (demo > 0) {
            switch (x) {
                case 1:
                    y = AccountType.SAVING;
                    demo = 0;
                    break;
                case 2:
                    y = AccountType.CURRENT;
                    demo = 0;
                    break;
                default:
                    System.out.println("Invalid Choise Please Enter valid choise :  ");
            }

        }
        sc.nextLine();

        System.out.print("Enter balance : ");
        double bal = sc.nextDouble();

        while (bal <= 10000) {
            System.out.println("Balance under 10000 is not valid ");
            System.out.print(" Enter Balance : ");
            bal = sc.nextDouble();
        }
        User us1 = new User(name, mob, email_id, address);
        Account a1 = new Account(us1, bal, y);
        BankRepository.account.put(a1.getAccountNumber(),a1);
        String record = LocalDateTime.now() + " | "+ "Credit" + " | " + bal;
        BankRepository.transactions.add(record);
        System.out.println(us1);
        System.out.println(a1);
    }
}

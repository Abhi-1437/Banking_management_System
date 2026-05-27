package main;

import java.util.Scanner;

import user.User;
import account.SavingAccount;
import account.CurrentAccount;
import account.Account;
import bank.BankService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("******** BANK MANAGEMENT SYSTEM ********");

        // User Input
        System.out.print("Enter USER ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter USERNAME: ");
        String name = sc.nextLine();

        User user = new User(id, name);

        System.out.println("\nUser Created Successfully");
        user.displayUser();

        // Account Type
        System.out.println("\nSelect Account Type");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");

        int type = sc.nextInt();
     // Account Details
        System.out.print("Enter Account Number: ");
        int accNumber = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        // Create Account
        Account account;

        if (type == 1) {
            account = new SavingAccount(accNumber, balance);
        } else {
            account = new CurrentAccount(accNumber, balance);
        }

        // Start Bank Service
        BankService bank = new BankService();
        bank.start(account);

        sc.close();
    }
}
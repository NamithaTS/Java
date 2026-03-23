package com.bank.app;

import java.util.Scanner;
import com.bank.model.Account;
import com.bank.exception.*;

public class BankApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Account userAccount = new Account("Siddharth", 1000);

        int choice;

        do {
            System.out.println("\n==== Banking Menu ====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double depositAmt = input.nextDouble();
                        userAccount.deposit(depositAmt);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmt = input.nextDouble();
                        userAccount.withdraw(withdrawAmt);
                        break;

                    case 3:
                        userAccount.displayBalance();
                        break;

                    case 4:
                        System.out.println("Exiting application...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (InvalidAmountException | InsufficientBalanceException ex) {
                System.out.println("Error: " + ex.getMessage());
            }

        } while (choice != 4);

        input.close();
    }
}
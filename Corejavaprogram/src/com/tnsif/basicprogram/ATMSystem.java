package com.tnsif.basicprogram;

import java.util.Scanner;

public class ATMSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 10000;
        int pin = 1234;
        int choice;

        System.out.println("===== WELCOME TO ATM =====");

        System.out.print("Enter your ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == pin) {

            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Available Balance: Rs." + balance);
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        int deposit = sc.nextInt();

                        if (deposit > 0) {
                            balance = balance + deposit;
                            System.out.println("Deposit Successful!");
                            System.out.println("Updated Balance: Rs." + balance);
                        } else {
                            System.out.println("Invalid Amount!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        int withdraw = sc.nextInt();

                        if (withdraw > 0 && withdraw <= balance) {
                            balance = balance - withdraw;
                            System.out.println("Please Collect Your Cash");
                            System.out.println("Remaining Balance: Rs." + balance);
                        } else {
                            System.out.println("Insufficient Balance or Invalid Amount!");
                        }
                        break;

                    case 4:
                        System.out.println("Thank You for Using ATM!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 4);

        } else {
            System.out.println("Incorrect PIN!");
        }

        sc.close();
    }
}
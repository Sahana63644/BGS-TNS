package com.tnsif.basicprogram;

import java.util.Scanner;

public class electric {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customer name :");
        String name = sc.nextLine();

        System.out.println("Enter Units Consumed :");
        int units = sc.nextInt();

        double bill;

        if (units <= 100) {
            bill = units * 2;
        }
        else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        }
        else {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }

        System.out.println("\n----Electricity Bill----");
        System.out.println("Customer name : " + name);
        System.out.println("Units consumed : " + units);
        System.out.println("Total bill : " + bill);

        sc.close();
    }
}
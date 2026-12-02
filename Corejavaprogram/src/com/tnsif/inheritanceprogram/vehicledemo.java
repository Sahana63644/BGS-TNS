
package com.tnsif.inheritanceprogram;

import java.util.Scanner;

class Vehicle {
    String brand;
    double rentperday;

    public Vehicle(String brand, double rentperday) {
        super();
        this.brand = brand;
        this.rentperday = rentperday;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rentperday);
    }
}

class Car extends Vehicle {
    int seatingCapacity;

    public Car(String brand, double rentperday, int seatingCapacity) {
        super(brand, rentperday);
        this.seatingCapacity = seatingCapacity;
    }

    void displayCarDetails() {
        displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}

public class vehicledemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter rent per day: ");
        double rent = sc.nextDouble();

        System.out.print("Enter seating capacity: ");
        int capacity = sc.nextInt();

        Car c = new Car(brand, rent, capacity);

        System.out.println("\n--- Vehicle Details ---");
        c.displayCarDetails();

        sc.close();
    }
}

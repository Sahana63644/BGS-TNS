
package com.tnsif.basicprogram;

public class Constructordemo {

    String brand;
    String model;
    int price;

    // Default Constructor
    Constructordemo() {
        brand = "Samsung";
        model = "Galaxy S24";
        price = 50000;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        Constructordemo m1 = new Constructordemo();
        m1.display();

    }
}

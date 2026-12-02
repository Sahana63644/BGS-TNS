
package com.tnsif.basicprogram;

public class Parametriseddemo {

    String brand;
    int ram;
    int storage;

    // Parameterized Constructor
    Parametriseddemo(String brand, int ram, int storage) {
        this.brand = brand;
        this.ram = ram;
        this.storage = storage;
    }

    // Display Method
    void display() {
        System.out.println("Laptop Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        Parametriseddemo l1 = new Parametriseddemo("HP", 8, 512);
        Parametriseddemo l2 = new Parametriseddemo("Dell", 16, 1024);
        Parametriseddemo l3 = new Parametriseddemo("Lenovo", 16, 512);

        l1.display();
        l2.display();
        l3.display();
    }
}


package com.tnsif.polymorshim;

class HotelBooking {

    // Method 1: Calculate booking for normal room
    double calculateBooking(int days) {
        return days * 1500;
    }

    // Method 2: Calculate booking based on room type
    double calculateBooking(int days, String roomType) {

        if (roomType.equalsIgnoreCase("Deluxe")) {
            return days * 2500;
        }
        else if (roomType.equalsIgnoreCase("Suite")) {
            return days * 4000;
        }
        else {
            return days * 1500;
        }
    }

    // Method 3: Calculate booking with extra guests
    double calculateBooking(int days, String roomType, int extraguest) {

        double roomCharge = calculateBooking(days, roomType);
        double guestCharge = extraguest * days * 500;

        return roomCharge + guestCharge;
    }
}

public class Methodoverdemo {

    public static void main(String[] args) {

        HotelBooking h = new HotelBooking();

        System.out.println("Normal Room: " + h.calculateBooking(2));

        System.out.println("Deluxe Room: " + h.calculateBooking(2, "Deluxe"));

        System.out.println("Suite with Extra Guest: " +
                h.calculateBooking(2, "Suite", 2));
    }
}

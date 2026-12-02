
package com.tnsif.inheritanceprogram;

import java.util.Scanner;

// Parent Class
class Patient {
    String patientname;
    int age;

    public Patient(String patientname, int age) {
        this.patientname = patientname;
        this.age = age;
    }

    void displayPatient() {
        System.out.println("Patient Name: " + patientname);
        System.out.println("Age: " + age);
    }
}

// Child Class
class Appointment extends Patient {
    String doctorname;
    String appointmentdate;

    public Appointment(String patientname, int age,
            String doctorname, String appointmentdate) {

        super(patientname, age);
        this.doctorname = doctorname;
        this.appointmentdate = appointmentdate;
    }

    void displayAppointment() {
        displayPatient();
        System.out.println("Doctor: " + doctorname);
        System.out.println("Appointment Date: " + appointmentdate);
    }
}

// Grandchild Class
class Consultation extends Appointment {
    double consultationfee;
    String diagnosis;

    public Consultation(String patientname, int age,
            String doctorname, String appointmentdate,
            double consultationfee, String diagnosis) {

        super(patientname, age, doctorname, appointmentdate);
        this.consultationfee = consultationfee;
        this.diagnosis = diagnosis;
    }

    void displayConsultation() {
        displayAppointment();
        System.out.println("Consultation Fee: " + consultationfee);
        System.out.println("Diagnosis: " + diagnosis);
    }
}

// Main Class
public class HospitalSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient Name: ");
        String patientname = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctorname = sc.nextLine();

        System.out.print("Enter Appointment Date: ");
        String appointmentdate = sc.nextLine();

        System.out.print("Enter Consultation Fee: ");
        double fee = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Diagnosis: ");
        String diagnosis = sc.nextLine();

        Consultation c = new Consultation(
            patientname, age, doctorname,
            appointmentdate, fee, diagnosis
        );

        System.out.println("\n===== HOSPITAL DETAILS =====");

        c.displayConsultation();

        sc.close();
    }
}

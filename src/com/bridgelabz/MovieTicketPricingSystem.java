package com.bridgelabz.test;

import java.util.Scanner;

public class MovieTicketPricingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Enter number of tickets: ");
        int noOfTickets = sc.nextInt();

        System.out.println("Enter ticket type...is it weekend (true or false): ");
        boolean isWeekend = sc.nextBoolean();

        if (age <= 0 && noOfTickets <= 0) {
            System.out.println("Invalid input.");
        }

        double pricePerTicket = 200;
        double total = 0;


        if (age < 12) {
            pricePerTicket = pricePerTicket * 0.5;
        } else if (age > 60) {
            pricePerTicket = pricePerTicket * 0.7;
        }

        if (isWeekend) {
            pricePerTicket = pricePerTicket + 50;
        }

        //totalPrice
        total = pricePerTicket * noOfTickets;

        if (total > 3000) {
            pricePerTicket = pricePerTicket * 0.9;
        }

        System.out.println("Your total amount is: " + total);

    }
}

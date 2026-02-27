package com.bridgelabz.test;

import java.util.Scanner;

public class GymMemberShip {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of months: ");
        int months = sc.nextInt();

        System.out.println("Are you a student? (true/false)");
        boolean isStudent = sc.nextBoolean();

        System.out.println("Do you have annual plan? (true/false)");
        boolean isAnnualPlan = sc.nextBoolean();

        if (months <= 0) {
            System.out.println("Invalid input");
            return;
        }

        double totalFee = 0;

        // Check annual plan first
        if (isAnnualPlan) {
            totalFee = 10000;
        }
        else {
            totalFee = months * 1000;

            // Duration discount
            if (months >= 6) {
                totalFee = totalFee - (totalFee * 0.10);
            }

            // Student discount
            if (isStudent) {
                totalFee = totalFee - (totalFee * 0.05);
            }
        }

        System.out.println("Final Membership Fee: ₹" + totalFee);


    }
}
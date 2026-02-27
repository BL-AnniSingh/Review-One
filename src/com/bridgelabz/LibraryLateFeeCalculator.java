package com.bridgelabz.test;

import java.util.Scanner;

public class LibraryLateFeeCalculator {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of late days: ");
        int daysLate = sc.nextInt();
        sc.nextLine();  // consume leftover newline

        System.out.print("Enter member type (REGULAR/PREMIUM): ");
        String memberType = sc.nextLine();

        if (daysLate <= 0) {
            System.out.println("No fine");
            return;
        }

        double total = 0;
        int remainingDays = daysLate;

        // First 5 days → ₹2 per day
        if (remainingDays <= 5) {
            total = remainingDays * 2;
            remainingDays = 0;
        } else {
            total = 5 * 2;
            remainingDays -= 5;
        }

        // Next 5 days → ₹5 per day
        if (remainingDays > 0) {
            if (remainingDays <= 5) {
                total += remainingDays * 5;
                remainingDays = 0;
            } else {
                total += 5 * 5;
                remainingDays -= 5;
            }
        }

        // Above 10 days → ₹10 per day
        if (remainingDays > 0) {
            total += remainingDays * 10;
        }

        // Premium discount (20%)
        if (memberType.equals("PREMIUM")) {
            total -= total * 0.20;
        }

        // Cap at ₹500
        if (total > 500) {
            total = 500;
        }

        System.out.println("Final Fine: ₹" + total);

    }
}

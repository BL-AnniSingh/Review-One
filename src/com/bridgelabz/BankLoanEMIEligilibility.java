package com.bridgelabz.test;

import java.util.Scanner;

public class BankLoanEMIEligilibility {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter monthly income: ");
        double monthlyIncome = sc.nextDouble();

        System.out.println("Enter your Existing EMI: ");
        double existingEMI = sc.nextDouble();

        System.out.println("Enter requested EMI: ");
        double requestedEMI = sc.nextDouble();

        if(monthlyIncome <=0 || existingEMI <= 0 || requestedEMI <= 0) {
            System.out.println("Invalid input..values must be greater than 0");
        }

        double totalEMI =existingEMI + requestedEMI;

        //checking if total EMI exceed 50% of income
        if(totalEMI >0.5*monthlyIncome) {
            System.out.println("Not Eligible");
        }

        double emiRatio=totalEMI/monthlyIncome;

        if(emiRatio <0.30){
            System.out.println("Eligible -Low Risk");
        } else if (emiRatio >0.30 && emiRatio <=0.50) {
            System.out.println("Eligible -Medium Risk");
        }
        else {
            System.out.println("Not Eligible");
        }

    }
}

package com.bridgelabz.test;

import java.util.Scanner;

public class ATMWithdrawalSystem {
    static void main() {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter account balance:");
        int balance=sc.nextInt();

        System.out.println("Enter withdraw amount:");
        int withdraw=sc.nextInt();

        System.out.println("Are you a premium user ? (True/False): ");
        boolean isPremiumUser=sc.nextBoolean();

        int serviceCharge=0;
        if(withdraw <= 0){
            System.out.println("Invalid transaction: ");
        }
        if(withdraw%100!=0){
            System.out.println("Amount must be multiple of 100");

        }

        if (withdraw > balance){
            System.out.println("Insufficient balance");
        }

        if(!isPremiumUser){
            serviceCharge=10;
        }

        int totalDeduction=withdraw+serviceCharge;

        //Minium balance check(Minium balance should be 500)
        if(balance-totalDeduction<500){
            System.out.println("Transaction denied . Minium balance must be 500");
        }
        balance=balance-totalDeduction;
        System.out.println("Transaction done..Remaining balance: "+balance);
    }
}

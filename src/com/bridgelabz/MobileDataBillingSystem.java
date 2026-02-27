package com.bridgelabz.test;

import java.util.Scanner;

public class MobileDataBillingSystem {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter data used: ");
        int dataUsedGB = sc.nextInt();

        System.out.println("Enter plan Limit: ");
        int planLimitGB = sc.nextInt();

        System.out.println("Is it family plan ?(true/false): ");
        boolean isFamilyPlan = sc.nextBoolean();

        if (dataUsedGB < 0 || planLimitGB < 0) {
            System.out.println("Invalid input");
        }

        int baseBill = 299;
        int totalBill = baseBill;
        int extraGB = 0;

        //checking extra uses
        if(dataUsedGB>planLimitGB){
            extraGB=planLimitGB-dataUsedGB;
            totalBill=totalBill+extraGB*20;
        }
        //Applying family discount
        if(isFamilyPlan){
            totalBill=totalBill-50;
        }
        if(totalBill<199){
            totalBill=199;
        }
        System.out.println("Total bill: "+totalBill);
    }
}

package com.bridgelabz.test;

import java.util.Scanner;

public class WaterBillCalculation {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter units consumed: ");
        int unitsConsumed = sc.nextInt();

        System.out.println("Has subsidy? (true/false): ");
        boolean hasSubsidy = sc.nextBoolean();

        //Validation
        if(unitsConsumed<=0){
            System.out.println("Invalid inputs");
        }

        int remainingUnits = unitsConsumed;
        double total=0;

        //First 50 units(3 rupess)
        if(remainingUnits <=50){
            total = remainingUnits*3;
            remainingUnits=0;
        }
        else {
            total=50*3;
            remainingUnits=remainingUnits-50;
        }
        //Next 100 units(5 rupees per units)
        if(remainingUnits >0){
            if(remainingUnits <=100){
                total=total+remainingUnits*5;
                remainingUnits=0;
            }
            else{
                total=total+remainingUnits*100*5;

            }
        }
        //Above 150 uits (rupees 8 per units)
        if(remainingUnits>0){
            total=total+remainingUnits*8;
        }

        //Apply 15% subsidy if applicable
        if (hasSubsidy){
            total=total-(total*0.15);
        }
        //Add maintenance fee if bill > 3000
        if(total>3000){
            total=total+200;
        }
        //printing final bill
        System.out.println("Total water bill: "+total);
    }
}

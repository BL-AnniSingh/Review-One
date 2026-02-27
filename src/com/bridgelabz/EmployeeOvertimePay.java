package com.bridgelabz.test;

import java.util.Scanner;

public class EmployeeOvertimePay {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter hours worked:");
        int hoursWorked = sc.nextInt();

        System.out.println("Enter hourly rate");
        double hourlyRate = sc.nextDouble();
        //Validation
        if(hoursWorked>=0 && hoursWorked<=0){
            System.out.println("Invalid input...");

        }

        int overtimeHours =0;
        double grossSalary=0;

        if(hoursWorked<=40){
            grossSalary=hoursWorked*hourlyRate;
        }
        else {
            overtimeHours=hoursWorked-40;
            grossSalary=40*hourlyRate+overtimeHours*1.5*hoursWorked;
        }



    }
}

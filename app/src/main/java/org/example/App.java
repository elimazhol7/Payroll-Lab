package org.example;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        final double HOURLY_RATE = 16.78;
        final double OVERTIME_RATE = HOURLY_RATE * 1.5;
        final int REGULAR_HOURS = 40;
        final double SOC_SEC_TAX = 0.06;
        final double FED_TAX = 0.14;
        final double STATE_TAX = 0.05;
        final double UNION_DUES = 10.00;
        final double INSURANCE_UNDER_3 = 15.00;
        final double INSURANCE_3_OR_MORE = 35.00;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Payroll Program!\n");

        System.out.print("How many hours did you work this week? ");
        double hoursWorked = 0;
        while (true) {
            try {
                hoursWorked = Double.parseDouble(scanner.nextLine());
                if (hoursWorked < 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid non-negative number for hours: ");
            }
        }

        System.out.print("How many dependents do you have? ");
        int dependents = 0;
        while (true) {
            try {
                dependents = Integer.parseInt(scanner.nextLine());
                if (dependents < 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid non-negative integer for dependents: ");
            }
        }

        // Gross pay calculation
        double grossPay;
        if (hoursWorked > REGULAR_HOURS) {
            grossPay = (REGULAR_HOURS * HOURLY_RATE) + ((hoursWorked - REGULAR_HOURS) * OVERTIME_RATE);
        } else {
            grossPay = hoursWorked * HOURLY_RATE;
        }

        // Deductions
        double socSec = grossPay * SOC_SEC_TAX;
        double fedTax = grossPay * FED_TAX;
        double stateTax = grossPay * STATE_TAX;
        double unionDues = UNION_DUES;
        double insurance = (dependents >= 3) ? INSURANCE_3_OR_MORE : INSURANCE_UNDER_3;

        double totalDeductions = socSec + fedTax + stateTax + unionDues + insurance;
        double netPay = grossPay - totalDeductions;

        // Output report
        System.out.println("\nPayroll Stub:\n");
        System.out.printf("   Hours:   %.2f\n", hoursWorked);
        System.out.printf("    Rate:   %.2f $/hr\n", HOURLY_RATE);
        System.out.printf("   Gross:   $ %7.2f\n", grossPay);
        System.out.println();
        System.out.printf("  SocSec:   $ %7.2f\n", socSec);
        System.out.printf("  FedTax:   $ %7.2f\n", fedTax);
        System.out.printf("   StTax:   $ %7.2f\n", stateTax);
        System.out.printf("   Union:   $ %7.2f\n", unionDues);
        System.out.printf("     Ins:   $ %7.2f\n", insurance);
        System.out.println();
        System.out.printf("     Net:   $ %7.2f\n", netPay);

        System.out.println("\nThank you for using the Payroll Program!");
        scanner.close();
    }
}
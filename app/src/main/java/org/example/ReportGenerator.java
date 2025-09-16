package org.example;

public class ReportGenerator {
    public static void printReport(
        double hoursWorked, double hourlyRate, double grossPay,
        double socSec, double fedTax, double stateTax,
        double unionDues, double insurance, double netPay
    ) {
        System.out.println("\nPayroll Stub:\n");
        System.out.printf("   Hours:   %.2f\n", hoursWorked);
        System.out.printf("    Rate:   %.2f $/hr\n", hourlyRate);
        System.out.printf("   Gross:   $ %7.2f\n", grossPay);
        System.out.println();
        System.out.printf("  SocSec:   $ %7.2f\n", socSec);
        System.out.printf("  FedTax:   $ %7.2f\n", fedTax);
        System.out.printf("   StTax:   $ %7.2f\n", stateTax);
        System.out.printf("   Union:   $ %7.2f\n", unionDues);
        System.out.printf("     Ins:   $ %7.2f\n", insurance);
        System.out.println();
        System.out.printf("     Net:   $ %7.2f\n", netPay);
    }
}
package org.example;

public class PayrollCalculator {
    public static final double HOURLY_RATE = 16.78;
    public static final double OVERTIME_RATE = HOURLY_RATE * 1.5;
    public static final int REGULAR_HOURS = 40;
    public static final double SOC_SEC_TAX = 0.06;
    public static final double FED_TAX = 0.14;
    public static final double STATE_TAX = 0.05;
    public static final double UNION_DUES = 10.00;
    public static final double INSURANCE_UNDER_3 = 15.00;
    public static final double INSURANCE_3_OR_MORE = 35.00;

    public static double calculateGrossPay(double hoursWorked) {
        if (hoursWorked > REGULAR_HOURS) {
            return (REGULAR_HOURS * HOURLY_RATE) + ((hoursWorked - REGULAR_HOURS) * OVERTIME_RATE);
        } else {
            return hoursWorked * HOURLY_RATE;
        }
    }

    public static double calculateSocSec(double grossPay) {
        return grossPay * SOC_SEC_TAX;
    }

    public static double calculateFedTax(double grossPay) {
        return grossPay * FED_TAX;
    }

    public static double calculateStateTax(double grossPay) {
        return grossPay * STATE_TAX;
    }

    public static double calculateInsurance(int dependents) {
        return (dependents >= 3) ? INSURANCE_3_OR_MORE : INSURANCE_UNDER_3;
    }
}
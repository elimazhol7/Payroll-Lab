package org.example;

public class Employee {
    private double hoursWorked;
    private int dependents;

    public Employee(double hoursWorked, int dependents) {
        this.hoursWorked = hoursWorked;
        this.dependents = dependents;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public int getDependents() {
        return dependents;
    }
}
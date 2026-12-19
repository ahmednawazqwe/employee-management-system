package com.se423l.employee;

public class Employee {
    private final String name;
    private final double monthlySalary;

    public Employee(String name, double monthlySalary) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name must not be blank");
        }
        validateSalary(monthlySalary);
        this.name = name.trim();
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12.0;
    }

    public double calculateSalaryBonus() {
        double bonusRate = monthlySalary < 100000.0 ? 0.10 : 0.20;
        return monthlySalary * bonusRate;
    }

    private static void validateSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0.0) {
            throw new IllegalArgumentException("Salary must be a finite, non-negative value");
        }
    }
}

package com.se423l.employee;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeTest {

    @Test
    void shouldCalculateAnnualSalary() {
        Employee employee = new Employee("Ahmed Khan", 50000.0);

        assertEquals(600000.0, employee.calculateAnnualSalary(), 0.001);
    }

    @Test
    void shouldCalculateTenPercentBonusForSalaryBelowThreshold() {
        Employee employee = new Employee("Low Salary Employee", 99999.99);

        assertEquals(9999.999, employee.calculateSalaryBonus(), 0.001);
    }

    @Test
    void shouldCalculateFifteenPercentBonusAtThreshold() {
        Employee employee = new Employee("Threshold Employee", 100000.0);

        assertEquals(15000.0, employee.calculateSalaryBonus(), 0.001);
    }

    @Test
    void shouldCalculateFifteenPercentBonusAboveThreshold() {
        Employee employee = new Employee("High Salary Employee", 150000.0);

        assertEquals(22500.0, employee.calculateSalaryBonus(), 0.001);
    }

    @Test
    void shouldRejectNegativeSalary() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Invalid Employee", -1.0));
    }

    @Test
    void shouldRejectInfiniteAndNonNumericSalary() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Infinite Employee", Double.POSITIVE_INFINITY));
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("NaN Employee", Double.NaN));
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("  ", 40000.0));
    }
}

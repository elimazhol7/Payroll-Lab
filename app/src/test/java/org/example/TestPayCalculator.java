package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestPayCalculator {

    @Test
    void testCalculateGrossPay_NoOvertime() {
        double gross = PayrollCalculator.calculateGrossPay(38);
        assertEquals(16.78 * 38, gross, 0.01);
    }

    @Test
    void testCalculateGrossPay_WithOvertime() {
        double gross = PayrollCalculator.calculateGrossPay(45);
        double expected = (16.78 * 40) + (16.78 * 1.5 * 5);
        assertEquals(expected, gross, 0.01);
    }

    @Test
    void testCalculateSocSec() {
        assertEquals(6.00, PayrollCalculator.calculateSocSec(100), 0.01);
    }

    @Test
    void testCalculateFedTax() {
        assertEquals(14.00, PayrollCalculator.calculateFedTax(100), 0.01);
    }

    @Test
    void testCalculateStateTax() {
        assertEquals(5.00, PayrollCalculator.calculateStateTax(100), 0.01);
    }

    @Test
    void testCalculateInsurance_Under3() {
        assertEquals(15.00, PayrollCalculator.calculateInsurance(2), 0.01);
    }

    @Test
    void testCalculateInsurance_ThreeOrMore() {
        assertEquals(35.00, PayrollCalculator.calculateInsurance(3), 0.01);
    }
}
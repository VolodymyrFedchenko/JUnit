package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SumDoubleTest {

    private Calculator calculator;
    private static final double DELTA = 0.0001;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @Test
    void testSumOfTwoPositiveNumbers() {
        double result = calculator.sum(2.5, 3.5);
        assertEquals(6.0, result, DELTA);
    }

    @Test
    void testSumOfPositiveAndNegative() {
        double result = calculator.sum(5.5, -3.5);
        assertEquals(2.0, result, DELTA);
    }

    @Test
    void testSumWithZero() {
        double result = calculator.sum(0.0, 0.0);
        assertEquals(0.0, result, DELTA);
    }

    @Test
    void testSumWithDecimalPrecision() {
        double result = calculator.sum(0.1, 0.2);
        assertEquals(0.3, result, DELTA);
    }
}

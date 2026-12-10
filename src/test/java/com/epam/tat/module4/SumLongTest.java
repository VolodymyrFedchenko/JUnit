package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SumLongTest {

    private Calculator calculator;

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
        long result = calculator.sum(2L, 3L);
        assertEquals(5L, result);
    }

    @Test
    void testSumOfPositiveAndNegative() {
        long result = calculator.sum(5L, -3L);
        assertEquals(2L, result);
    }

    @Test
    void testSumWithZero() {
        long result = calculator.sum(0L, 0L);
        assertEquals(0L, result);
    }
}

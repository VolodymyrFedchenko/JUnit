package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CosTest {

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
    void testCosOfOne() {
        double input = 1.0;
        double expected = Math.cos(input);
        double actual = calculator.cos(input);

        assertEquals(expected, actual, DELTA,
                "Очікували косинус (cos(1.0) ≈ 0.5403), " +
                        "але отримали синус (sin(1.0) ≈ 0.8415) через баг у методі cos()");
    }
}
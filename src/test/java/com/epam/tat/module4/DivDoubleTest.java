package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DivDoubleTest {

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

    @ParameterizedTest
    @CsvSource({
            "10.0, 2.0, 5.0",
            "9.0, 3.0, 3.0",
            "-10.0, 2.0, -5.0"
    })
    void divDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.div(a, b), DELTA,
                () -> "div(" + a + ", " + b + ") should equal " + expected);
    }

    @Test
    void divDoubleByZeroReturnsInfinity() {
        double result = calculator.div(10.0, 0.0);
        assertEquals(Double.POSITIVE_INFINITY, result,
                () -> "div(10.0, 0.0) should equal positive infinity");
    }
}
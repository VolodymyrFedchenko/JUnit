package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class   PowTest {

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
            "2.0, 3.0, 8.0",
            "5.0, 2.0, 25.0",
            "10.0, 0.0, 1.0"
    })
    void pow(double a, double b, double expected) {
        assertEquals(expected, calculator.pow(a, b), DELTA,
                () -> "pow(" + a + ", " + b + ") should equal " + expected);
    }
}
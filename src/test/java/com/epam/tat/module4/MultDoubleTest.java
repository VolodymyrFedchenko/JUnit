package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MultDoubleTest {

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
            "2.5, 2.0, 5.0",
            "3.0, 3.0, 9.0",
            "0.0, 5.0, 0.0"
    })
    void multDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.mult(a, b), DELTA,
                () -> "mult(" + a + ", " + b + ") should equal " + expected);
    }
}

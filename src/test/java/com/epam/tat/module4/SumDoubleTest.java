package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SubDoubleTest {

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
            "5.5, 3.5, 2.0",
            "10.0, 20.0, -10.0",
            "0.0, 0.0, 0.0"
    })
    void subDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.sub(a, b), DELTA,
                () -> "sub(" + a + ", " + b + ") should equal " + expected);
    }
}
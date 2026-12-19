package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SqrtTest {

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
            "16.0, 4.0",
            "25.0, 5.0",
            "0.0, 0.0"
    })
    void sqrt(double a, double expected) {
        assertEquals(expected, calculator.sqrt(a), DELTA,
                () -> "sqrt(" + a + ") should equal " + expected);
    }
}

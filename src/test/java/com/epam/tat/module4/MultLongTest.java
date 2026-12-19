package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MultLongTest {

    private Calculator calculator;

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
            "4, 5, 20",
            "-3, 4, -12",
            "0, 100, 0"
    })
    void multLong(long a, long b, long expected) {
        assertEquals(expected, calculator.mult(a, b),
                () -> "mult(" + a + ", " + b + ") should equal " + expected);
    }
}
package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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

    @ParameterizedTest
    @CsvSource({
            "5, 3, 2",
            "10, 20, -10",
            "0, 0, 0",
            "-5, -3, -2"
    })
    void sumLong(long a, long b, long expected) {
        assertEquals(expected, calculator.sub(a, b),
                () -> "sub(" + a + ", " + b + ") should equal " + expected);
    }
}
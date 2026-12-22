package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DivLongTest {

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
            "10, 2, 5",
            "9, 3, 3",
            "-10, 2, -5"
    })
    void divLong(long a, long b, long expected) {
        assertEquals(expected, calculator.div(a, b),
                () -> "div(" + a + ", " + b + ") should equal " + expected);
    }

    @Test
    void divLongByZeroThrowsException() {
        assertThrows(NumberFormatException.class, () -> calculator.div(10L, 0L),
                "Dividing by zero should throw NumberFormatException");
    }
}
package com.epam.tat.module4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CtgTest {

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
            "0.7853981633974483, 1.0",
            "0.5235987755982988, 1.7320508075688772"
    })
    void ctg(double a, double expected) {
        assertEquals(expected, calculator.ctg(a), DELTA,
                () -> "ctg(" + a + ") should equal " + expected);
    }
}
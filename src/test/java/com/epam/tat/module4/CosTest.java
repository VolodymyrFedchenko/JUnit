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
    void testCosOfZero() {
        double result = calculator.cos(0);
        assertEquals(1.0, result, DELTA,
                "BUG: cos(0) має повертати 1.0 (математично правильно), " +
                        "але метод має дефект - він фактично викликає Math.sin() замість Math.cos(), " +
                        "тому повертає 0.0 замість 1.0");
    }

    @Test
    void testCosOfPi() {
        double result = calculator.cos(Math.PI);
        assertEquals(-1.0, result, DELTA,
                "BUG: cos(PI) має повертати -1.0, " +
                        "але через дефект (використання sin() замість cos()) результат буде ~0.0");
    }

    @Test
    void testCosOfPiDividedByTwo() {
        double result = calculator.cos(Math.PI / 2);
        assertEquals(0.0, result, DELTA,
                "Цей тест ПРОЙДЕ навіть з багом, бо cos(PI/2)=0 і sin(PI/2)=1... " +
                        "ПОЧЕКАЙ - насправді sin(PI/2)=1, а не 0! Тест теж впаде.");
    }
}

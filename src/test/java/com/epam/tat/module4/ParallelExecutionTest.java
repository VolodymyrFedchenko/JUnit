package com.epam.tat.module4;

import org.junit.jupiter.api.Test;

class ParallelExecutionTest {

    @Test
    void firstSlowTest() {
        Timeout.sleep(2);
    }

    @Test
    void secondSlowTest() {
        Timeout.sleep(2);
    }

    @Test
    void thirdSlowTest() {
        Timeout.sleep(2);
    }
}
# Calculator Unit Tests
## Project Description
Unit tests for `calculator-1.0.jar` library, written using JUnit 5.
Created as part of "[Specialization] Automated testing in Java" course.

## Technologies
- Java 23
- Maven 3.9.16
- JUnit 5 (Jupiter) 5.11.0

## Project Structure
```

src/test/java/com/epam/tat/module4/
├── SumLongTest.java 
├── SumDoubleTest.java
├── SubLongTest.java
├── SubDoubleTest.java
├── MultLongTest.java
├── MultDoubleTest.java
├── DivLongTest.java
├── DivDoubleTest.java
├── PowTest.java
├── SqrtTest.java
├── SinTest.java
├── CosTest.java
├── TgTest.java
├── CtgTest.java
├── IsPositiveTest.java
├── IsNegativeTest.java
└── ParallelExecutionTest.java
```
## How to Run Tests

```bash
mvn clean test

Full execution log is available in test-results.log.

Parallel Execution
Configured via src/test/resources/junit-platform.properties.

Evidence: ParallelExecutionTest contains 3 tests, each with a
2-second delay (Timeout.sleep(2)). Sequential execution would take
approximately 6 seconds; actual execution took 2.026 seconds,
confirming parallel execution works correctly.

Author
Volodymyr Fedchenko

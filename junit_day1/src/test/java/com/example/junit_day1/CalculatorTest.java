package com.example.junit_day1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    // Arrange (object creation)
    Calculator calc = new Calculator();

    @Test
    void testAdditionPositiveNumbers() {

        // Act
        int result = calc.add(2, 3);

        // Assert
        assertEquals(5, result);
    }

    @Test
    void testAdditionWithZero() {
        int result = calc.add(5, 0);
        assertEquals(5, result);
    }

    @Test
    void testAdditionNegativeNumbers() {
        int result = calc.add(2, -3);
        assertEquals(-1, result);
    }
}
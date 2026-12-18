package com.example.pit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void addAddsTwoNumbers() {
        assertEquals(5, Calculator.add(2, 3));
        assertEquals(-1, Calculator.add(2, -3));
    }

    @Test
    void divideDivides() {
        assertEquals(3, Calculator.divide(9, 3));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.divide(1, 0));
    }

    @Test
    void isEvenWorks() {
        assertTrue(Calculator.isEven(4));
        assertFalse(Calculator.isEven(7));
    }

    @Test
    void maxReturnsLarger() {
        assertEquals(8, Calculator.max(8, 3));
        assertEquals(8, Calculator.max(3, 8));
    }
}

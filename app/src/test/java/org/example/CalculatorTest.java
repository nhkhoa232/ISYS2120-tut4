package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void add_test() {
         assertEquals(2, Calculator.add(1, 1));
    }
    @Test
    void minus_test() {
        assertEquals(0, Calculator.minus(1, 1));
    }
    @Test
    void multiply_test() {
        assertEquals(1, Calculator.multiply(1, 1));
    }
    @Test
    void divide_test() {
        assertEquals(1, Calculator.divide(1, 1));
    }
}

package com.devops;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(999, App.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, App.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(25, App.multiply(5, 5));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> App.divide(10, 0));
    }
}

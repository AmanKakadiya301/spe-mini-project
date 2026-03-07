package com.example.spe_mini_project;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testSquareRoot() {
        assertEquals(2.0, App.squareRoot(4.0), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSquareRootNegative() {
        try {
            App.squareRoot(-4.0);
        } catch (IllegalArgumentException e) {
            assertEquals("Cannot compute square root of negative number", e.getMessage());
            throw e;
        }
    }

    @Test
    public void testFactorial() {
        assertEquals(120, App.factorial(5));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFactorialNegative() {
        try {
            App.factorial(-5);
        } catch (IllegalArgumentException e) {
            assertEquals("Factorial of negative number undefined", e.getMessage());
            throw e;
        }
    }

    @Test
    public void testNaturalLog() {
        assertEquals(1.0, App.naturalLog(Math.E), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNaturalLogNonPositive() {
        try {
            App.naturalLog(0.0);
        } catch (IllegalArgumentException e) {
            assertEquals("Log of non-positive number undefined", e.getMessage());
            throw e;
        }
    }

    @Test
    public void testPower() {
        assertEquals(8.0, App.power(2.0, 3.0), 0.001);
    }
}

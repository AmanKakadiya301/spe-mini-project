package com.example.spe_mini_project;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testSquareRoot() {
        assertEquals(2.0, App.squareRoot(4.0), 0.001);
    }

    @Test
    public void testFactorial() {
        assertEquals(120, App.factorial(5));
    }

    @Test
    public void testNaturalLog() {
        assertEquals(1.0, App.naturalLog(Math.E), 0.001);
    }

    @Test
    public void testPower() {
        assertEquals(8.0, App.power(2,3), 0.001);
    }
}

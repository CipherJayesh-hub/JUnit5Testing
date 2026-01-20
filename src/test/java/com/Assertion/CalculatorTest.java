package com.Assertion;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

   Calculator calc = new Calculator();


   @BeforeEach
   void setUp() {
       // Initialize object before each test
       calc = new Calculator();
       System.out.println("Calculator initialized");
   }

    @AfterEach
    void tearDown() {
        // Clean up after each test
        calc = null;
        System.out.println("Calculator cleaned up");
    }
    @Test
    void add() {
       int result1 = Calculator.add(8,6);
       assertEquals(14,result1);
        System.out.println("Addition Operation Perform");
    }

    @Test
    void substract() {
       int result2 = Calculator.substract(7,2);
       assertEquals(5,result2);
        System.out.println("Substraction Operation Perform");
    }

    @Test
    void multiply() {
       int result3 = Calculator.multiply(6,4);
       assertEquals(24,result3);
        System.out.println("Multiplication Operation Perform");
    }

    @Test
    void divide() {
       int result4 = Calculator.divide(8,2);
       assertEquals(4,result4);
        System.out.println("Division Operation Perform");
    }

}
package com.Assertion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionHandlingTest {
    ExceptionHandling exception = new ExceptionHandling();


    @Test
    void divide() {
        assertThrows(ArithmeticException.class, () -> {
            exception.divide(10, 0);
          //  System.out.println("Exception is occured");
        });

 //     --- Test Failed ---
//        void divide2 (){
//        assertThrows(ArithmeticException.class , () -> {
//            exception.divide(0,5);
//        });

    }
}
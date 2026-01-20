package com.Assertion;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilityTest {

    StringUtility str = new StringUtility();
//    @BeforeEach
//    void setUp() {
//        // Initialize before each test
//
//    }
//
//    @AfterEach
//    void tearDown() {
//        // Cleanup after each test
//    }

    // -------- Tests for reverse(String) --------

    @Test
    void Reverse(){
        String result1 = StringUtility.reverse("Java");
        assertEquals("avaJ",result1);
    }

    @Test
    void CheckNull(){
        String result2 = StringUtility.reverse(" ");
        assertEquals(" ",result2);
    }

    @Test
    void Null(){
        String result3 = StringUtility.reverse(null);
        assertNull(result3);
    }

    //---------- Test for IsEmpty -------------

    @Test
    void NullString(){
        assertTrue(StringUtility.isEmpty(null));
    }
    @Test
    void StringIsEmpty(){
        assertTrue(StringUtility.isEmpty(""));
    }
    @Test
    void StringNotNull(){
        assertFalse(StringUtility.isEmpty("Java"));
    }


}
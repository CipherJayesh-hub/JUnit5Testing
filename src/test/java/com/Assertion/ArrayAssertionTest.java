package com.Assertion;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayAssertionTest {
    ArrayAssertion arrass = new ArrayAssertion();

    @Test
    void sort() {
        int[] input = {5,9,7,5,4,8,2,1,6,3};
        int[] output = {1,2,3,4,5,5,6,7,8,9};

        int[] expected = arrass.sort(input);

        assertArrayEquals(expected,output);

    }
// -- Failed Case --
//    @Disabled("Failed Case")
//    @Test
//    void sort1() {
//        int[] input1 = {5,9,7,5,4,8,2,1,6,3};
//        int[] output1 = {1,2,3,4,5,6,7,8,9};
//
//        int[] expected1 = arrass.sort(input1);
//
//        assertArrayEquals(expected1,output1);
//
//    }
}
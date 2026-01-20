package com.Assertion;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class NumberUtilsTest {


    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 10, 0, -2})
    void isEven_ShouldReturnTrue_ForEvenNumbers(int number) {
        NumberUtils numberUtils = new NumberUtils();
        assertTrue(numberUtils.isEven(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 7, 9, -1})
    void isEven_ShouldReturnFalse_ForOddNumbers(int number) {
        NumberUtils numberUtils = new NumberUtils();
        assertFalse(numberUtils.isEven(number));
    }


    // -- Custom test --
    @ParameterizedTest
    @ValueSource(ints = {-9, -8, -7, -5, -6, -1, -2, -7})
    void CheckNumber_Is_Even_Or_Not(int number) {
        NumberUtils numU = new NumberUtils();
        assertTrue(numU.isEven(number));

    }



}

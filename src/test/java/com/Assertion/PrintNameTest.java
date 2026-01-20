package com.Assertion;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintNameTest {

    PrintName Exe = new PrintName();
    @Test
    void execute1() {
        assertEquals("Executed Program",Exe.execute());
    }

    @Disabled
    @DisplayName("Feature under development")
    @Test
    void execute2(){
       assertEquals("Feature under development" , Exe.execute());
    }
}
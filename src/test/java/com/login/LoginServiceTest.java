package com.login;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

class LoginServiceTest {

    LoginService loginService;

    @BeforeEach
    void setup() {
        loginService = new LoginService();
    }

    // ------------------ ParameterizedTest ------------------
    @ParameterizedTest
    @CsvSource({
            "admin, admin123, true",
            "admin, wrongpass, false",
            "user, admin123, false"
    })
    void testLoginParameterized(String username, String password, boolean expected) {
        boolean result = loginService.login(username, password);
        assertEquals(expected, result);
    }

    // ------------------ assertThrows ------------------
    @Test
    void testLoginWithNullValues() {
        assertThrows(IllegalArgumentException.class, () ->
                loginService.login(null, "password"));
    }

    // ------------------ assertTimeout ------------------
    @Test
    void testLoginPerformance() {
        assertTimeout(Duration.ofMillis(300), () ->
                loginService.loginWithDelay());
    }

    // ------------------ Nested Tests ------------------
    @Nested
    class InvalidLoginTests {

        @Test
        void testBlankUsername() {
            assertThrows(IllegalArgumentException.class, () ->
                    loginService.login("", "admin123"));
        }

        @Test
        void testBlankPassword() {
            assertThrows(IllegalArgumentException.class, () ->
                    loginService.login("admin", ""));
        }
    }

    // ------------------ Assumptions ------------------
    @Test
    void testOnlyOnWindows() {
        assumeTrue(System.getProperty("os.name").toLowerCase().contains("windows"));
        assertTrue(loginService.login("admin", "admin123"));
    }

    // ------------------ OS Based ------------------
    @Test
    @EnabledOnOs(OS.WINDOWS)
    void testEnabledOnWindowsOnly() {
        assertTrue(loginService.login("admin", "admin123"));
    }

    // ------------------ JRE Based ------------------
    @Test
    @EnabledOnJre(JRE.JAVA_17)
    void testOnlyOnJava17() {
        assertTrue(loginService.login("admin", "admin123"));
    }
}

/*
TEST CASE EXPLANATION:
1. @BeforeEach initializes LoginService before every test execution.
2. @ParameterizedTest with @CsvSource tests multiple login inputs in one test method.
3. assertEquals verifies expected login success or failure.
4. assertThrows checks exception handling for null or blank credentials.
5. assertTimeout ensures login logic completes within defined time limits.
6. @Nested groups invalid login test cases for better readability and structure.
7. Assumptions are used to conditionally execute tests based on OS.
8. @EnabledOnOs runs test only on specific operating systems.
9. @EnabledOnJre runs test only on specific Java versions.
10. This test class demonstrates real-world JUnit 5 features in a mini login use case.
*/


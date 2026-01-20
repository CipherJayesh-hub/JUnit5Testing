package com.login;
import java.time.Duration;

public class LoginService {

    public boolean login(String username, String password) {

        if (username == null || password == null) {
            throw new IllegalArgumentException("Username or Password cannot be null");
        }

        if (username.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Username or Password cannot be blank");
        }

        // Simulated valid credentials
        if (username.equals("admin") && password.equals("admin123")) {
            return true;
        }

        return false;
    }

    public void loginWithDelay() {
        try {
            Thread.sleep(200); // simulate slow operation
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

/*
LOGIC EXPLANATION:
1. LoginService is responsible for validating user login credentials.
2. The login() method first checks for null values to avoid NullPointerException.
3. Blank username or password is not allowed, so IllegalArgumentException is thrown.
4. A fixed credential (admin / admin123) is used to simulate real authentication.
5. If credentials match, method returns true; otherwise false.
6. loginWithDelay() simulates a slow operation to test performance using assertTimeout.
*/



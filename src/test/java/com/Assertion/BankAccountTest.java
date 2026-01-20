package com.Assertion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount(1000.0);
    }

    @Nested
    class DepositTests {

        @Test
        void deposit_ShouldIncreaseBalance() {
            account.deposit(500.0);
            assertEquals(1500.0, account.getBalance());
        }

        @Test
        void deposit_ShouldThrowException_WhenAmountIsNegative() {
            assertThrows(IllegalArgumentException.class, () -> {
                account.deposit(-100.0);
            });
        }

//        @Test
//        void JayeshDeposited(){
//        account.deposit(800);
//        assertEquals(2000,account.getBalance());
//        }
//
//        @Test
//    void damt () {
//            assertThrows(IllegalArgumentException.class, () -> {
//                account.deposit(-100.0);
//            });
//        }
//        }

        @Nested
        class WithdrawalTests {

            @Test
            void withdraw_ShouldDecreaseBalance() {
                account.withdraw(300.0);
                assertEquals(700.0, account.getBalance());
            }

            @Test
            void withdraw_ShouldThrowException_WhenInsufficientBalance() {
                assertThrows(IllegalArgumentException.class, () -> {
                    account.withdraw(2000.0);
                });
            }
        }
    }
}

/*
TEST LOGIC:
- @BeforeEach initializes a BankAccount with fixed balance before every test.
- @Nested is used to group related tests for better readability.
- DepositTests:
    - Verifies balance increases after deposit.
    - Verifies exception for invalid deposit amount.
- WithdrawalTests:
    - Verifies balance decreases after withdrawal.
    - Verifies exception when withdrawing more than balance.
- This ensures independent, organized, and maintainable test cases.
*/

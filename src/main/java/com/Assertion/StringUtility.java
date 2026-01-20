package com.Assertion;

public class StringUtility {

        // Reverse the given string
        // Handle empty string
        // Handle null input safely
        public static String reverse(String input) {
            if (input == null) {
                return null;
            }
            if (input.isEmpty()) {
                return "";
            }
            String reversed = "";
            for (int i = input.length() - 1; i >= 0; i--) {
                reversed = reversed + input.charAt(i);
            }
            return reversed;
        }

        // Return true if string is null or empty
        // Return false otherwise
        public static boolean isEmpty(String input) {
            return input == null || input.isEmpty();
        }
    }



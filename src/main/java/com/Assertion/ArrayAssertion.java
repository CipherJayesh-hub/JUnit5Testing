package com.Assertion;

import java.util.Arrays;

public class ArrayAssertion {
    // -- this logic is input an array and check array is not null --

    public int[] sort(int arr[]){
        if (arr == null){
            return null;
        }

        // -- this logic copy an array to copy variable and sort then return --
        int copy[] = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }
}

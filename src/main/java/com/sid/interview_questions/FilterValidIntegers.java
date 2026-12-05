/**
 * Given an array of daily temperatures, it returns an array where each element
 * indicates the number of days until a warmer temperature. If no warmer day exists, the value is 0.
 *
 * <p>Example:
 * Input: temperatures = [73,76,75,71,69,72,76,73]
 * Output: [1,0,4,2,1,1,0,0]
 */
package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Write a Java program to implement a method filterValidInteger() that accepts an array of strings and returns a list of valid integers.
 * <p>
 * The method should:
 * 1. Identify strings containing only numeric digits.
 * 2. Ignore invalid strings such as "abc", "def", and "a".
 * 3. Convert valid numeric strings into Integer values.
 * 4. Return the result as List<Integer>.
 * Input:
 * String[] arr = {"abc", "123", "32", "def", "a"};
 * <p>
 * <p>
 * Expected Output:
 * [123, 32]
 */
public final class FilterValidIntegers {

    public static List<Integer> filterValidInteger(String[] arr) {

        return Arrays.stream(arr)
                .filter(s -> s != null && s.matches("\\d+"))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        String[] arr = {"abc", "123", "32", "def", "a"};
        List<Integer> result = filterValidInteger(arr);

        System.out.println("Original Array: " + Arrays.toString(arr));
        System.out.println("Valid Integers: " + result);
    }

}

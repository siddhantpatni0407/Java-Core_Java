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

/**
 * Write a Java program to implement a method stableThresholdSplit() that accepts an integer array and a threshold value.
 * <p>
 * The method should rearrange the array into two groups:
 * 1. All elements smaller than the threshold should appear first.
 * 2. All elements greater than or equal to the threshold should appear afterward.
 * 3. The relative order of elements within each group must remain unchanged (stable partition).
 * Input:
 * int[] arr = {8, 3, 6, 2, 5, 1, 9, 4};
 * int threshold = 5;
 * <p>
 * Expected Output:
 * [3, 2, 1, 4, 8, 6, 5, 9]
 */

public final class StableThresholdSplit {
    public static int[] stableThresholdSplit(int[] arr, int threshold) {

        int[] result = new int[arr.length];
        int index = 0;

        // First group: elements smaller than threshold
        for (int num : arr) {
            if (num < threshold) {
                result[index++] = num;
            }
        }

        // Second group: elements greater than or equal to threshold
        for (int num : arr) {
            if (num >= threshold) {
                result[index++] = num;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {8, 3, 6, 2, 5, 1, 9, 4};
        int threshold = 5;

        int[] result = stableThresholdSplit(arr, threshold);

        System.out.println("Original Array: " +
                Arrays.toString(arr));

        System.out.println("Result Array: " +
                Arrays.toString(result));
    }

}

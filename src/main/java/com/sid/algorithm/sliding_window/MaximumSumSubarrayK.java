package com.sid.algorithm.sliding_window;

/** Find the maximum sum of any contiguous subarray of exactly k elements. O(n) time, O(1) space. */
public class MaximumSumSubarrayK {
    public static long maximumSum(int[] numbers, int k) {
        if (numbers == null || k <= 0 || k > numbers.length) {
            throw new IllegalArgumentException("Require 1 <= k <= array length");
        }
        long windowSum = 0;
        for (int i = 0; i < k; i++) windowSum += numbers[i];
        long maximum = windowSum;
        for (int right = k; right < numbers.length; right++) {
            windowSum += numbers[right] - numbers[right - k];
            maximum = Math.max(maximum, windowSum);
        }
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println(maximumSum(new int[]{2, 1, 5, 1, 3, 2}, 3)); // 9
    }
}

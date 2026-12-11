package com.sid.algorithm.two_pointers;

import java.util.Arrays;

/** Find two indices whose values add to target in a sorted array. O(n) time, O(1) space. */
public class TwoSumSortedArray {
    public static int[] findPair(int[] numbers, int target) {
        if (numbers == null) return new int[]{-1, -1};
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            long sum = (long) numbers[left] + numbers[right];
            if (sum == target) return new int[]{left, right};
            if (sum < target) left++;
            else right--;
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(findPair(new int[]{1, 2, 4, 6, 10}, 8))); // [1, 3]
    }
}

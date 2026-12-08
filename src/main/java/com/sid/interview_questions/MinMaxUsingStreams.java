package com.sid.interview_questions;

import java.util.Arrays;
import java.util.IntSummaryStatistics;

/**
 * Find minimum and maximum values in an integer array using Java 8 Streams.
 *
 * Time Complexity : O(N)
 * Space Complexity: O(1) auxiliary space
 *
 * @author Siddhant Patni
 */
public class MinMaxUsingStreams {

    public static void main(String[] args) {
        int[] numbers = {12, 5, 8, 21, 3, 17};

        IntSummaryStatistics statistics = Arrays.stream(numbers)
                .summaryStatistics();

        if (statistics.getCount() == 0) {
            System.out.println("Array is empty");
            return;
        }

        System.out.println("Minimum: " + statistics.getMin());
        System.out.println("Maximum: " + statistics.getMax());
    }
}

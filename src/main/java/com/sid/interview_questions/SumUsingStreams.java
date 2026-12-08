package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;

/**
 * Calculate the sum of numbers using Java 8 Streams.
 */
public class SumUsingStreams {

    public static int calculateSum(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Input list must not be null");
        }

        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);
        System.out.println("Sum: " + calculateSum(numbers));
    }
}

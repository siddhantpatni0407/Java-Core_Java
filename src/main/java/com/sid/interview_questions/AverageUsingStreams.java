package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

/**
 * Calculate the average of numbers using Java 8 Streams.
 */
public class AverageUsingStreams {

    public static OptionalDouble calculateAverage(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Input list must not be null");
        }

        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average();
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);
        OptionalDouble average = calculateAverage(numbers);

        System.out.println(average.isPresent()
                ? "Average: " + average.getAsDouble()
                : "Average: not available (empty list)");
    }
}

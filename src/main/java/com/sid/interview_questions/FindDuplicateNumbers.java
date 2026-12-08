package com.sid.interview_questions;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Find duplicate numbers in a list using Java 8 Streams.
 */
public class FindDuplicateNumbers {

    public static List<Integer> findDuplicates(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Input list must not be null");
        }

        return numbers.stream()
                .collect(Collectors.groupingBy(
                        number -> number,
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5);
        System.out.println("Duplicate numbers: " + findDuplicates(numbers));
    }
}

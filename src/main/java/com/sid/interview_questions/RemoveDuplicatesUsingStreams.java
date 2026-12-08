package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Remove duplicate values preserving encounter order using distinct().
 */
public class RemoveDuplicatesUsingStreams {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3);

        List<Integer> distinct = numbers
                .stream()
                .distinct()
                .toList();
        System.out.println("Without duplicates: " + distinct);
    }
}

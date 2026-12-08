package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Convert all strings in a list to uppercase using Java 8 Streams.
 *
 * @author Siddhant Patni
 */
public class ConvertStringsToUpperCase {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("java", "spring", "microservices");

        List<String> upperCaseWords = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upperCaseWords);
    }
}

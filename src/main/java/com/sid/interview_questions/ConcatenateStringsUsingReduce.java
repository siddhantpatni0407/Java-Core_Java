package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;

/**
 * Concatenate strings using Stream.reduce().
 */
public class ConcatenateStringsUsingReduce {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("Java", " ", "8", " ", "Streams");

        String result =
                words
                        .stream()
                        .reduce("", String::concat);

        System.out.println("Concatenated string: " + result);
    }
}

package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;

/**
 * Check whether any element matches a condition using anyMatch().
 */
public class AnyMatchExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 7, 10, 15, 21);

        boolean containsEven =
                numbers
                        .stream()
                        .anyMatch(n -> n % 2 == 0);

        System.out.println("Contains an even number: " + containsEven);
    }
}

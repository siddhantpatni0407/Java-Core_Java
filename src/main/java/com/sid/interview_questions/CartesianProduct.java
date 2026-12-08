package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Generate the Cartesian product of two lists using flatMap().
 */
public class CartesianProduct {

    public static void main(String[] args) {

        List<String> colors = Arrays.asList("Red", "Blue");
        List<Integer> sizes = Arrays.asList(1, 2, 3);
        List<String> combinations =
                colors
                        .stream()
                        .flatMap(color -> sizes
                                .stream()
                                .map(size -> color + "-" + size))
                        .collect(Collectors.toList());
        System.out.println(combinations);
    }
}

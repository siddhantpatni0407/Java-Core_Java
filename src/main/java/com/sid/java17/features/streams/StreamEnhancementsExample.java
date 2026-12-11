package com.sid.java17.features.streams;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Demonstrates Stream.toList, mapMulti, takeWhile and dropWhile.
 */
public class StreamEnhancementsExample {
    public static void main(String[] args) {
        List<String> names = List.of("siddhant", "aarav", "mira");
        List<String> upper = names.stream().map(String::toUpperCase).toList();
        System.out.println("toList: " + upper);

        List<Integer> values = List.of(2, 4, 6, 7, 8, 10);
        System.out.println("takeWhile: " + values.stream().takeWhile(n -> n % 2 == 0).toList());
        System.out.println("dropWhile: " + values.stream().dropWhile(n -> n % 2 == 0).toList());

        List<Integer> factors = List.of(2, 3, 4).stream()
                .<Integer>mapMulti((n, out) -> {
                    for (int i = 1; i <= n; i++) if (n % i == 0) out.accept(i);
                }).collect(Collectors.toList());
        System.out.println("mapMulti factors: " + factors);
    }
}

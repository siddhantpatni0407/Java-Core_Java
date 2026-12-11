package com.sid.java_basic_concepts.string;

import java.util.StringJoiner;

/**
 * Builds delimited strings with optional prefix and suffix.
 */
public class StringJoinerExample {
    public static void main(String[] args) {
        StringJoiner joiner = new StringJoiner(", ", "[", "]");
        joiner.add("Java").add("Spring Boot").add("Microservices");
        System.out.println(joiner);
    }
}
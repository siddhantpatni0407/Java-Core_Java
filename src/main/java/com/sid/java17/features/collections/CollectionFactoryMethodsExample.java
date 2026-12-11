package com.sid.java17.features.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Java 9: List.of, Set.of and Map.of create unmodifiable collections.
 */
public class CollectionFactoryMethodsExample {
    public static void main(String[] args) {
        List<String> languages = List.of("Java", "Kotlin", "Scala");
        Set<Integer> versions = Set.of(8, 11, 17, 21);
        Map<String, Integer> releases = Map.of("Java", 17, "Spring", 6);
        System.out.println(languages);
        System.out.println(versions);
        System.out.println(releases);
    }
}

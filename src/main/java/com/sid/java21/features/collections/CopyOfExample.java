package com.sid.java21.features.collections;

import java.util.ArrayList;
import java.util.List;

/**
 * Java 10 collection copy API; retained here as a prerequisite/related API.
 */
public class CopyOfExample {
    public static void main(String[] args) {
        List<String> original = List.of("A", "B", "C");
        List<String> mutable = new ArrayList<>(original);
        mutable.add("D");
        List<String> copy = List.copyOf(mutable);
        System.out.println("Original: " + original);
        System.out.println("Mutable copy: " + mutable);
        System.out.println("Unmodifiable snapshot: " + copy);
    }
}
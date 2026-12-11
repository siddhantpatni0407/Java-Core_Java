package com.sid.java21.features.collections;

import java.util.LinkedHashMap;
import java.util.SequencedMap;

/**
 * Java 21: SequencedMap provides first/last entries, reversed view and endpoint updates.
 */
public class SequencedMapExample {
    public static void main(String[] args) {
        SequencedMap<String, Integer> values = new LinkedHashMap<>();
        values.put("First", 1);
        values.put("Second", 2);
        values.put("Third", 3);
        System.out.println("First: " + values.firstEntry());
        System.out.println("Last: " + values.lastEntry());
        System.out.println("Reverse: " + values.reversed());
        System.out.println("Poll first: " + values.pollFirstEntry());
        System.out.println("Remaining: " + values);
    }
}
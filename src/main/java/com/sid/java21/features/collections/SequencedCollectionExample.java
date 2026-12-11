package com.sid.java21.features.collections;

import java.util.LinkedHashSet;
import java.util.SequencedSet;

/**
 * Java 21: SequencedCollection/SequencedSet expose first, last and reversed views.
 */
public class SequencedCollectionExample {
    public static void main(String[] args) {
        SequencedSet<String> values = new LinkedHashSet<>();
        values.addFirst("First");
        values.addLast("Last");
        values.add("Middle");
        System.out.println("Forward: " + values);
        System.out.println("First: " + values.getFirst());
        System.out.println("Last: " + values.getLast());
        System.out.println("Reversed: " + values.reversed());
    }
}
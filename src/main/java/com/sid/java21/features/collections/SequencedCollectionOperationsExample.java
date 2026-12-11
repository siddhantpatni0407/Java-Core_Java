package com.sid.java21.features.collections;

import java.util.ArrayList;
import java.util.SequencedCollection;

/**
 * Java 21: SequencedCollection provides endpoint operations and a reversed view.
 */
public class SequencedCollectionOperationsExample {
    public static void main(String[] args) {
        SequencedCollection<String> values = new ArrayList<>();
        values.addFirst("First");
        values.addLast("Last");
        values.addFirst("New first");
        System.out.println("Values: " + values);
        System.out.println("First: " + values.getFirst());
        System.out.println("Last: " + values.getLast());
        System.out.println("Reversed: " + values.reversed());
        System.out.println("Removed last: " + values.removeLast());
    }
}
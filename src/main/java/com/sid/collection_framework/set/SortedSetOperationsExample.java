package com.sid.collection_framework.set;

import java.util.NavigableSet;
import java.util.TreeSet;

/** Demonstrates SortedSet/NavigableSet range and navigation operations. */
public class SortedSetOperationsExample {
    public static void main(String[] args) {
        NavigableSet<Integer> scores = new TreeSet<>();
        scores.addAll(java.util.List.of(45, 10, 70, 30, 90, 60));

        System.out.println("Sorted: " + scores);
        System.out.println("First / last: " + scores.first() + " / " + scores.last());
        System.out.println("Lower than 60: " + scores.lower(60));
        System.out.println("Floor of 60: " + scores.floor(60));
        System.out.println("Ceiling of 55: " + scores.ceiling(55));
        System.out.println("Higher than 60: " + scores.higher(60));
        System.out.println("Range [30, 70): " + scores.subSet(30, true, 70, false));
        System.out.println("Descending: " + scores.descendingSet());
    }
}

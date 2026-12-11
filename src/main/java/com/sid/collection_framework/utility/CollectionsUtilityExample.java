package com.sid.collection_framework.utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Demonstrates useful algorithms and wrappers from java.util.Collections. */
public class CollectionsUtilityExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(40, 10, 30, 20, 20));
        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);
        System.out.println("Binary search for 30: " + Collections.binarySearch(numbers, 30));
        System.out.println("Frequency of 20: " + Collections.frequency(numbers, 20));
        System.out.println("Min / max: " + Collections.min(numbers) + " / " + Collections.max(numbers));

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);
        List<Integer> readOnly = Collections.unmodifiableList(numbers);
        System.out.println("Unmodifiable view: " + readOnly);
    }
}

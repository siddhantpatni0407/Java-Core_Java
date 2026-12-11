package com.sid.collection_framework.iteration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Demonstrates fail-fast iteration and snapshot-style CopyOnWriteArrayList iteration. */
public class IteratorModificationExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4));
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() % 2 == 0) {
                iterator.remove(); // Safe removal through this iterator.
            }
        }
        System.out.println("After iterator removal: " + numbers);

        CopyOnWriteArrayList<String> concurrentList =
                new CopyOnWriteArrayList<>(List.of("A", "B", "C"));
        Iterator<String> snapshotIterator = concurrentList.iterator();
        concurrentList.add("D");
        System.out.print("Snapshot iterator sees: ");
        snapshotIterator.forEachRemaining(value -> System.out.print(value + " "));
        System.out.println();
        System.out.println("Current CopyOnWriteArrayList: " + concurrentList);
    }
}

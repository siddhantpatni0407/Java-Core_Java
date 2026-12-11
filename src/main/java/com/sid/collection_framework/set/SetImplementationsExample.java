package com.sid.collection_framework.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/** Demonstrates uniqueness and ordering characteristics of common Set implementations. */
public class SetImplementationsExample {
    public static void main(String[] args) {
        Set<Integer> hashSet = new HashSet<>(Set.of(30, 10, 20, 10));
        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(30);
        linkedHashSet.add(10);
        linkedHashSet.add(20);
        linkedHashSet.add(10);
        Set<Integer> treeSet = new TreeSet<>(linkedHashSet);

        System.out.println("HashSet (no iteration-order guarantee): " + hashSet);
        System.out.println("LinkedHashSet (insertion order): " + linkedHashSet);
        System.out.println("TreeSet (natural sorted order): " + treeSet);
        System.out.println("Contains 20: " + treeSet.contains(20));
        System.out.println("Unique element count: " + treeSet.size());
    }
}

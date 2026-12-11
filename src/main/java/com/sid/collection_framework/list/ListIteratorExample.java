package com.sid.collection_framework.list;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/** Demonstrates bidirectional traversal and safe modification using ListIterator. */
public class ListIteratorExample {
    public static void main(String[] args) {
        List<String> languages = new ArrayList<>(List.of("Java", "Python", "Go"));
        ListIterator<String> iterator = languages.listIterator();

        while (iterator.hasNext()) {
            String language = iterator.next();
            if ("Python".equals(language)) {
                iterator.set("Kotlin");
                iterator.add("JavaScript");
            }
        }
        System.out.println("After forward traversal and edits: " + languages);

        while (iterator.hasPrevious()) {
            System.out.println("Previous: " + iterator.previous());
        }
    }
}

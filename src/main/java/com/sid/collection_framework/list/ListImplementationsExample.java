package com.sid.collection_framework.list;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/** Compares common List implementations and their typical use cases. */
public class ListImplementationsExample {
    public static void main(String[] args) {
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Spring");
        arrayList.add("Kafka");

        List<String> linkedList = new LinkedList<>(arrayList);
        linkedList.add(1, "Collections");

        Vector<String> vector = new Vector<>(arrayList);
        vector.add("Docker");

        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);
        System.out.println("Vector (legacy synchronized List): " + vector);
        System.out.println("Random access from ArrayList: " + arrayList.get(1));
    }
}

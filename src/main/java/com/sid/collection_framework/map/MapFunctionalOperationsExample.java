package com.sid.collection_framework.map;

import java.util.HashMap;
import java.util.Map;

/** Demonstrates Java 8 Map default methods for concise and atomic per-key updates. */
public class MapFunctionalOperationsExample {
    public static void main(String[] args) {
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Laptop", 5);

        inventory.putIfAbsent("Phone", 10);
        inventory.computeIfPresent("Laptop", (product, quantity) -> quantity - 1);
        inventory.computeIfAbsent("Tablet", product -> 3);
        inventory.merge("Phone", 2, Integer::sum);

        System.out.println("Inventory: " + inventory);
        System.out.println("Laptop stock: " + inventory.getOrDefault("Laptop", 0));
        inventory.replaceAll((product, quantity) -> quantity + 1);
        System.out.println("After restocking: " + inventory);
    }
}

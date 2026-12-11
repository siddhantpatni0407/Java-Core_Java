package com.sid.collection_framework.map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/** Compares common Map implementations by ordering behavior. */
public class MapImplementationsExample {
    public static void main(String[] args) {
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        Map<Integer, String> treeMap = new TreeMap<>();

        int[] keys = {30, 10, 20};
        for (int key : keys) {
            hashMap.put(key, "Value-" + key);
            linkedHashMap.put(key, "Value-" + key);
            treeMap.put(key, "Value-" + key);
        }

        System.out.println("HashMap (no order guarantee): " + hashMap);
        System.out.println("LinkedHashMap (insertion order): " + linkedHashMap);
        System.out.println("TreeMap (sorted keys): " + treeMap);
    }
}

package com.sid.interview_questions;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/*
 * Interview Question:
 *
 * An LFU cache evicts the least frequently used item when the cache reaches
 * its capacity.
 *
 * Required Operations:
 *
 * 1. LFUCache(int capacity): Initialize the cache with a given capacity.
 *
 * 2. get(int key):
 *    - If the key exists in the cache, return its value.
 *    - If the key doesn't exist, return -1.
 *    - When a key is accessed, its use counter increases by 1.
 *
 * 3. put(int key, int value):
 *    - If the key already exists, update its value.
 *    - If the key doesn't exist, insert it into the cache.
 *    - When inserting a new key and the cache is at capacity, remove the
 *      least frequently used key first.
 *    - A newly inserted key starts with a use counter of 1.
 *    - Accessing a key (either updating or inserting) increases its use
 *      counter by 1.
 *
 * Tie-breaking rule:
 * If multiple keys have the same minimum frequency, evict the least recently
 * used key among them (LRU).
 *
 * Implementation:
 * HashMap + LinkedHashSet provides O(1) average time for get() and put().
 */
public class LFUCache {

    // Stores key -> value.
    private final Map<Integer, Integer> cache;

    // Stores key -> access frequency.
    private final Map<Integer, Integer> frequency;

    // Stores frequency -> keys in LRU-to-MRU order.
    private final Map<Integer, LinkedHashSet<Integer>> frequencyMap;

    private final int capacity;

    // Minimum frequency among the keys currently in the cache.
    private int minFrequency;

    public LFUCache(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }

        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.frequency = new HashMap<>();
        this.frequencyMap = new HashMap<>();
        this.minFrequency = 0;
    }

    /**
     * Returns the value for the key and increases its frequency.
     * Returns -1 when the key is not present.
     */
    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }

        increaseFrequency(key);
        return cache.get(key);
    }

    /**
     * Inserts a new key or updates an existing key.
     * Updating an existing key also increases its frequency.
     */
    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        // Existing key: update its value and count this as an access.
        if (cache.containsKey(key)) {
            cache.put(key, value);
            increaseFrequency(key);
            return;
        }

        // Cache is full: evict the LFU key.
        if (cache.size() == capacity) {
            LinkedHashSet<Integer> leastFrequentKeys =
                    frequencyMap.get(minFrequency);

            // LinkedHashSet keeps the least recently used key first.
            int keyToEvict = leastFrequentKeys.iterator().next();
            leastFrequentKeys.remove(keyToEvict);

            if (leastFrequentKeys.isEmpty()) {
                frequencyMap.remove(minFrequency);
            }

            cache.remove(keyToEvict);
            frequency.remove(keyToEvict);
        }

        // A newly inserted key starts with frequency 1.
        cache.put(key, value);
        frequency.put(key, 1);
        frequencyMap
                .computeIfAbsent(1, ignored -> new LinkedHashSet<>())
                .add(key);

        minFrequency = 1;
    }

    /**
     * Moves a key from its current frequency bucket to the next one.
     */
    private void increaseFrequency(int key) {
        int currentFrequency = frequency.get(key);

        LinkedHashSet<Integer> currentKeys =
                frequencyMap.get(currentFrequency);

        currentKeys.remove(key);

        // If the old minimum-frequency bucket becomes empty,
        // the minimum frequency increases by one.
        if (currentKeys.isEmpty()) {
            frequencyMap.remove(currentFrequency);

            if (minFrequency == currentFrequency) {
                minFrequency++;
            }
        }

        int newFrequency = currentFrequency + 1;
        frequency.put(key, newFrequency);

        // Re-inserting at the end marks this key as most recently used
        // within its new frequency bucket.
        frequencyMap
                .computeIfAbsent(newFrequency, ignored -> new LinkedHashSet<>())
                .add(key);
    }

    public static void main(String[] args) {
        LFUCache cache = new LFUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println("get(1): " + cache.get(1)); // 10

        cache.put(3, 30); // Evicts key 2 (frequency 1).

        System.out.println("get(2): " + cache.get(2)); // -1
        System.out.println("get(3): " + cache.get(3)); // 30

        cache.put(4, 40); // Evicts key 1 (frequency 2, LRU tie-break).

        System.out.println("get(1): " + cache.get(1)); // -1
        System.out.println("get(3): " + cache.get(3)); // 30
        System.out.println("get(4): " + cache.get(4)); // 40
    }
}

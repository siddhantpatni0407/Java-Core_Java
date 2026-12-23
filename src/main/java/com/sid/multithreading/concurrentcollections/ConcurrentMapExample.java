package com.sid.multithreading.concurrentcollections;

import java.util.concurrent.*;

/**
 * Uses ConcurrentHashMap.merge for atomic frequency updates.
 */
public class ConcurrentMapExample {
    public static void main(String[] a) throws InterruptedException {
        ConcurrentMap<String, Integer> counts = new ConcurrentHashMap<>();
        Runnable r = () -> {
            for (int i = 0; i < 10000; i++) counts.merge("java", 1, Integer::sum);
        };
        Thread x = new Thread(r), y = new Thread(r);
        x.start();
        y.start();
        x.join();
        y.join();
        System.out.println(counts);
    }
}
package com.sid.multithreading.synchronization;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Uses compare-and-set capable atomic operations instead of explicit locking.
 */
public class AtomicCounterExample {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        Runnable work = () -> {
            for (int i = 0; i < 100_000; i++) counter.incrementAndGet();
        };
        Thread first = new Thread(work);
        Thread second = new Thread(work);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Atomic count: " + counter.get());
    }
}

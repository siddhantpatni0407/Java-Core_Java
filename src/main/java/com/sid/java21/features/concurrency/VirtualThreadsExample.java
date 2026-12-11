package com.sid.java21.features.concurrency;

import java.util.concurrent.Executors;

/**
 * Java 21: virtual threads are lightweight threads suited to high-concurrency blocking workloads.
 */
public class VirtualThreadsExample {
    public static void main(String[] args) {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 10; i++) {
                int task = i;
                executor.submit(() -> System.out.println("Task " + task + " on " + Thread.currentThread()));
            }
        }
    }
}
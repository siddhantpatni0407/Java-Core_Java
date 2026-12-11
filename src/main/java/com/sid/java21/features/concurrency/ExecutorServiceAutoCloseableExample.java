package com.sid.java21.features.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Java 21: ExecutorService is AutoCloseable and waits for submitted tasks on close.
 */
public class ExecutorServiceAutoCloseableExample {
    public static void main(String[] args) {
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            for (int i = 1; i <= 4; i++) {
                int task = i;
                executor.submit(() -> System.out.println("Task " + task + " on " + Thread.currentThread().getName()));
            }
        }
        System.out.println("All submitted tasks completed before leaving the scope");
    }
}
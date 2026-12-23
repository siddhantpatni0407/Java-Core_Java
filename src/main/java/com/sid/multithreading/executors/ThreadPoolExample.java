package com.sid.multithreading.executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Submits independent Runnable tasks to a fixed-size ExecutorService.
 * The try-with-resources block closes the executor after queued work completes.
 */
public class ThreadPoolExample {

    public static void main(String[] args) {

        try (ExecutorService executor = Executors.newFixedThreadPool(5)) {

            for (int i = 1; i <= 10; i++) {
                int taskNumber = i;
                executor.submit(() -> {
                    System.out.println("Executing task " + taskNumber + " by " + Thread.currentThread().getName());
                });
            }

            executor.shutdown(); // Don't accept new tasks after this
        } // Pool of 5 threads
    }

}
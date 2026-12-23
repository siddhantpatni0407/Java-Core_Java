package com.sid.multithreading.futures;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Demonstrates Callable return values and Future result retrieval.
 */
public class CallableFutureExample {
    public static void main(String[] args) {
        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
            Callable<Integer> task = () -> 20 + 22;
            Future<Integer> future = executor.submit(task);
            try {
                System.out.println("Callable result: " + future.get());
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                System.err.println("Waiting for result was interrupted");
            } catch (ExecutionException exception) {
                System.err.println("Task failed: " + exception.getCause());
            }
        }
    }
}

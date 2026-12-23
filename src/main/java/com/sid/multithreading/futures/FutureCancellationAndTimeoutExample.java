package com.sid.multithreading.futures;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Demonstrates bounded waiting for a Future and cooperative task cancellation.
 *
 * get(timeout, unit) prevents an unbounded wait. cancel(true) requests
 * interruption; the task must respond to interruption to stop promptly.
 */
public class FutureCancellationAndTimeoutExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            Future<String> future = executor.submit(() -> {
                try {
                    Thread.sleep(TimeUnit.SECONDS.toMillis(10));
                    return "Completed";
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return "Cancelled after interruption";
                }
            });

            try {
                System.out.println(future.get(100, TimeUnit.MILLISECONDS));
            } catch (TimeoutException e) {
                System.out.println("Task exceeded the waiting deadline; requesting cancellation");
                future.cancel(true);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                future.cancel(true);
            } catch (ExecutionException e) {
                System.err.println("Task failed: " + e.getCause());
            }
        } finally {
            executor.shutdownNow();
        }
    }
}

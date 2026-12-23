package com.sid.multithreading.executors;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Demonstrates bounded executor queues and CallerRunsPolicy backpressure.
 *
 * Once the single worker and the single queue slot are occupied, the
 * rejection policy runs the next task on the submitting thread. This slows
 * producers instead of silently growing an unbounded task queue.
 */
public class ThreadPoolRejectionPolicyExample {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch releaseWorker = new CountDownLatch(1);

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                1, 1,
                0L, TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<>(1),
                new ThreadPoolExecutor.CallerRunsPolicy());

        try {
            executor.execute(() -> {
                try {
                    System.out.println("Worker started: " + Thread.currentThread().getName());
                    releaseWorker.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            executor.execute(() -> System.out.println("Queued task: " + Thread.currentThread().getName()));

            // Worker and queue are occupied, so CallerRunsPolicy executes this on main.
            executor.execute(() -> System.out.println("Backpressure task: " + Thread.currentThread().getName()));
        } finally {
            releaseWorker.countDown();
            executor.shutdown();
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        }
    }
}

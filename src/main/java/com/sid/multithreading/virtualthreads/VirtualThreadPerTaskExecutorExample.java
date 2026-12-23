package com.sid.multithreading.virtualthreads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates Java 21's virtual-thread-per-task executor.
 *
 * It creates a virtual thread for each submitted task. This is well suited
 * to high-concurrency workloads that spend time waiting on I/O; it does not
 * make CPU-bound work execute faster.
 */
public class VirtualThreadPerTaskExecutorExample {
    public static void main(String[] args) throws Exception {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<String>> results = new ArrayList<>();

            for (int i = 1; i <= 20; i++) {
                int taskId = i;
                results.add(executor.submit(() -> {
                    TimeUnit.MILLISECONDS.sleep(50);
                    return "Task " + taskId + " on " + Thread.currentThread();
                }));
            }

            for (Future<String> result : results) {
                System.out.println(result.get());
            }
        }
    }
}

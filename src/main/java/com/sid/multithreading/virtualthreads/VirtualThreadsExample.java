package com.sid.multithreading.virtualthreads;

import java.util.ArrayList;
import java.util.List;

/**
 * Java 21 virtual threads for lightweight, high-concurrency blocking tasks.
 */
public class VirtualThreadsExample {
    public static void main(String[] a) throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            int id = i;
            threads.add(Thread.ofVirtual().name("virtual-" + id).start(() -> {
                try {
                    Thread.sleep(100);
                    System.out.println("Task " + id + " on " + Thread.currentThread());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }));
        }
        for (Thread t : threads) t.join();
    }
}
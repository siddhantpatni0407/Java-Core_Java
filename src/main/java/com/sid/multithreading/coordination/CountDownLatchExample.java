package com.sid.multithreading.coordination;

import java.util.concurrent.CountDownLatch;

/**
 * Main thread waits until all workers complete their tasks.
 */
public class CountDownLatchExample {
    public static void main(String[] a) throws InterruptedException {
        CountDownLatch done = new CountDownLatch(3);
        for (int i = 1; i <= 3; i++) {
            int id = i;
            new Thread(() -> {
                try {
                    Thread.sleep(id * 100L);
                    System.out.println("Worker " + id + " done");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            }).start();
        }
        done.await();
        System.out.println("All workers completed");
    }
}
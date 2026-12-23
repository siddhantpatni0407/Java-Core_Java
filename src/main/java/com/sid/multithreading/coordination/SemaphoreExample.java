package com.sid.multithreading.coordination;

import java.util.concurrent.Semaphore;

/**
 * Restricts concurrent access to a resource with a fixed number of permits.
 */
public class SemaphoreExample {
    public static void main(String[] a) {
        Semaphore semaphore = new Semaphore(2);
        for (int i = 1; i <= 5; i++) {
            int id = i;
            new Thread(() -> {
                boolean acquired = false;
                try {
                    semaphore.acquire();
                    acquired = true;
                    System.out.println("Using resource " + id);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    if (acquired) semaphore.release();
                }
            }).start();
        }
    }
}
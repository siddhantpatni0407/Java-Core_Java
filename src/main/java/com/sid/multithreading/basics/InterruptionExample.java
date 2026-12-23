package com.sid.multithreading.basics;

/**
 * Demonstrates cooperative cancellation using thread interruption.
 */
public class InterruptionExample {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Worker stopped cooperatively");
        });
        worker.start();
        Thread.sleep(300);
        worker.interrupt();
        worker.join();
    }
}
package com.sid.multithreading.basics;

/**
 * Handles exceptions that escape a thread's run method.
 */
public class UncaughtExceptionHandlerExample {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            throw new IllegalStateException("Sample worker failure");
        });
        worker.setUncaughtExceptionHandler((thread, error) -> System.err.println(thread.getName() + " failed: " + error.getMessage()));
        worker.start();
        worker.join();
    }
}
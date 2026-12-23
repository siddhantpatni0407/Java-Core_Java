package com.sid.multithreading.basics;

/**
 * Prints representative Thread.State values during a worker's lifecycle.
 */
public class ThreadLifecycleExample {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(300);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "lifecycle-worker");

        System.out.println("Before start: " + worker.getState()); // NEW
        worker.start();
        System.out.println("After start: " + worker.getState());  // often RUNNABLE or TIMED_WAITING
        worker.join();
        System.out.println("After completion: " + worker.getState()); // TERMINATED
    }
}

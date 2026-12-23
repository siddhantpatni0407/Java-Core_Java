package com.sid.multithreading.synchronization;

/**
 * Demonstrates visibility of a stop flag; volatile does not make compound updates atomic.
 */
public class VolatileFlagExample {
    private static volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            long iterations = 0;
            while (running) iterations++;
            System.out.println("Worker observed stop after " + iterations + " iterations");
        }, "volatile-worker");

        worker.start();
        Thread.sleep(100);
        running = false;
        worker.join();
    }
}

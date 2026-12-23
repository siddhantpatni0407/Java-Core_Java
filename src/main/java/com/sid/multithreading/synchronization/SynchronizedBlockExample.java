package com.sid.multithreading.synchronization;

/**
 * Demonstrates a synchronized block.
 *
 * A block synchronizes on a chosen monitor and protects only the critical
 * section, whereas a synchronized instance method locks the whole method
 * on the current object.
 */
public class SynchronizedBlockExample {
    private final Object monitor = new Object();
    private int count;

    public void increment() {
        // Only the shared-state update is performed while holding the monitor.
        synchronized (monitor) {
            count++;
        }
    }

    public int getCount() {
        synchronized (monitor) {
            return count;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedBlockExample counter = new SynchronizedBlockExample();
        Runnable task = () -> {
            for (int i = 0; i < 50_000; i++) {
                counter.increment();
            }
        };

        Thread first = new Thread(task, "worker-1");
        Thread second = new Thread(task, "worker-2");
        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("Expected 100000, actual " + counter.getCount());
    }
}

package com.sid.multithreading.synchronization;

/**
 * Protects a shared mutable counter with an intrinsic monitor.
 */
public class SynchronizedCounterExample {
    private int count;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedCounterExample counter = new SynchronizedCounterExample();
        Runnable work = () -> {
            for (int i = 0; i < 100_000; i++) counter.increment();
        };
        Thread first = new Thread(work);
        Thread second = new Thread(work);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Expected 200000, actual " + counter.getCount());
    }
}

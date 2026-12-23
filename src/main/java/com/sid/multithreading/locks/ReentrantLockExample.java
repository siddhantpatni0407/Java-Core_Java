package com.sid.multithreading.locks;

import java.util.concurrent.locks.ReentrantLock;

/**
 * Shows explicit lock/unlock with guaranteed release.
 */
public class ReentrantLockExample {
    private final ReentrantLock lock = new ReentrantLock();
    private int count;

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    public int get() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] a) throws InterruptedException {
        var c = new ReentrantLockExample();
        Runnable r = () -> {
            for (int i = 0; i < 50000; i++) c.increment();
        };
        Thread x = new Thread(r), y = new Thread(r);
        x.start();
        y.start();
        x.join();
        y.join();
        System.out.println(c.get());
    }
}
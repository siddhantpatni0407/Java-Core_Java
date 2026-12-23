package com.sid.multithreading.locks;

import java.util.concurrent.locks.*;

/**
 * Allows concurrent readers while writers obtain exclusive access.
 */
public class ReadWriteLockExample {
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private int value;

    public int read() {
        lock.readLock().lock();
        try {
            return value;
        } finally {
            lock.readLock().unlock();
        }
    }

    public void write(int v) {
        lock.writeLock().lock();
        try {
            value = v;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public static void main(String[] a) {
        var x = new ReadWriteLockExample();
        x.write(42);
        System.out.println(x.read());
    }
}
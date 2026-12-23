package com.sid.multithreading.locks;

import java.util.concurrent.locks.StampedLock;

/**
 * Demonstrates optimistic reads with validation and write locking.
 */
public class StampedLockExample {
    private final StampedLock lock = new StampedLock();
    private int x, y;

    public int[] read() {
        long stamp = lock.tryOptimisticRead();
        int a = x, b = y;
        if (!lock.validate(stamp)) {
            stamp = lock.readLock();
            try {
                a = x;
                b = y;
            } finally {
                lock.unlockRead(stamp);
            }
        }
        return new int[]{a, b};
    }

    public void update(int a, int b) {
        long stamp = lock.writeLock();
        try {
            x = a;
            y = b;
        } finally {
            lock.unlockWrite(stamp);
        }
    }

    public static void main(String[] args) {
        var point = new StampedLockExample();
        point.update(10, 20);
        System.out.println(java.util.Arrays.toString(point.read()));
    }
}
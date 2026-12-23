package com.sid.multithreading.locks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Demonstrates Condition as a replacement for monitor wait/notify.
 *
 * A Condition is associated with a Lock. await() atomically releases the
 * lock while waiting and reacquires it before returning. Always await in a
 * while loop because wake-ups may be spurious.
 */
public class ConditionLockExample {
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition dataAvailable = lock.newCondition();
    private boolean ready;

    public void awaitReady() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (!ready) {
                dataAvailable.await();
            }
            System.out.println("Worker received the signal");
        } finally {
            lock.unlock();
        }
    }

    public void signalReady() {
        lock.lock();
        try {
            ready = true;
            dataAvailable.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ConditionLockExample example = new ConditionLockExample();
        CountDownLatch waiting = new CountDownLatch(1);

        Thread worker = new Thread(() -> {
            waiting.countDown();
            try {
                example.awaitReady();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "condition-worker");

        worker.start();
        waiting.await();
        // The signal is safe even if it happens just before await(): ready is checked in a loop.
        example.signalReady();
        worker.join();
    }
}

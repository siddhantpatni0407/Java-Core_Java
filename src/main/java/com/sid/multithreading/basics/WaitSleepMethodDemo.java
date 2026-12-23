package com.sid.multithreading.basics;

/**
 * Demonstrates the key difference:
 * Thread.sleep() pauses without releasing an owned monitor;
 * Object.wait() releases that object's monitor until notification/timeout.
 */
public class WaitSleepMethodDemo {
    private static final Object LOCK = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread waiter = new Thread(() -> {
            synchronized (LOCK) {
                try {
                    System.out.println("Waiter owns monitor and calls wait()");
                    LOCK.wait();
                    System.out.println("Waiter reacquired monitor after notification");
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "waiter");

        waiter.start();
        Thread.sleep(100); // Give waiter time to enter wait().
        synchronized (LOCK) {
            System.out.println("Notifier acquired monitor while waiter is waiting");
            LOCK.notifyAll();
            Thread.sleep(200); // Still owns LOCK while sleeping.
            System.out.println("Notifier still owns monitor after sleep()");
        }
        waiter.join();
    }
}

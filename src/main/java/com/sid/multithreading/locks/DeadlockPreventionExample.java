package com.sid.multithreading.locks;

/**
 * Avoids lock-order deadlock by acquiring locks in a consistent global order.
 */
public class DeadlockPreventionExample {
    private static final Object FIRST = new Object(), SECOND = new Object();

    private static void work() {
        synchronized (FIRST) {
            synchronized (SECOND) {
                System.out.println(Thread.currentThread().getName() + " acquired both");
            }
        }
    }

    public static void main(String[] a) throws InterruptedException {
        Thread x = new Thread(DeadlockPreventionExample::work), y = new Thread(DeadlockPreventionExample::work);
        x.start();
        y.start();
        x.join();
        y.join();
    }
}
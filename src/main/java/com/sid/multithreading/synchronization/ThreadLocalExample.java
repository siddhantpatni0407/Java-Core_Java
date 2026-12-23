package com.sid.multithreading.synchronization;

/**
 * Stores request context independently per thread; removes values after use.
 */
public class ThreadLocalExample {
    private static final ThreadLocal<String> REQUEST_ID = new ThreadLocal<>();

    private static void process(String id) {
        REQUEST_ID.set(id);
        try {
            System.out.println(Thread.currentThread().getName() + " -> " + REQUEST_ID.get());
        } finally {
            REQUEST_ID.remove();
        }
    }

    public static void main(String[] a) throws InterruptedException {
        Thread x = new Thread(() -> process("req-1")), y = new Thread(() -> process("req-2"));
        x.start();
        y.start();
        x.join();
        y.join();
    }
}
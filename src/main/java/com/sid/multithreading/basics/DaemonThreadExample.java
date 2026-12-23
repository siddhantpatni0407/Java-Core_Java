package com.sid.multithreading.basics;

/**
 * Demonstrates daemon threads, which do not keep the JVM alive by themselves.
 */
public class DaemonThreadExample {
    public static void main(String[] args) throws InterruptedException {
        Thread daemon = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "background-daemon");
        daemon.setDaemon(true);
        daemon.start();
        Thread.sleep(250);
        daemon.interrupt();
        daemon.join();
        System.out.println("Main completed");
    }
}
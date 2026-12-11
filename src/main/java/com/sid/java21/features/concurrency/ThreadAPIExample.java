package com.sid.java21.features.concurrency;

/**
 * Java 21: virtual-thread builder and thread identity APIs.
 */
public class ThreadAPIExample {
    public static void main(String[] args) throws InterruptedException {
        Thread virtual = Thread.ofVirtual().name("demo-virtual").start(() -> System.out.println("Running: " + Thread.currentThread()));
        Thread platform = Thread.ofPlatform().name("demo-platform").unstarted(() -> System.out.println("Running: " + Thread.currentThread()));
        platform.start();
        virtual.join();
        platform.join();
        System.out.println("Virtual? " + virtual.isVirtual());
        System.out.println("Platform? " + platform.isVirtual());
    }
}
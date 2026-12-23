package com.sid.multithreading.basics;

/**
 * Demonstrates creating and starting a thread by extending Thread.
 */
public class ThreadCreationExample extends Thread {
    @Override
    public void run() {
        System.out.println("Running on " + Thread.currentThread().getName());
    }

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new ThreadCreationExample();
        worker.setName("thread-creation-worker");
        worker.start();
        worker.join();
        System.out.println("Worker completed");
    }
}

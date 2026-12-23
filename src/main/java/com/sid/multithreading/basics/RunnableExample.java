package com.sid.multithreading.basics;

/**
 * Demonstrates task/thread separation using Runnable and a lambda expression.
 */
public class RunnableExample {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println("Task executed by "
                + Thread.currentThread().getName());
        Thread worker = new Thread(task, "runnable-worker");
        worker.start();
        worker.join();
    }
}

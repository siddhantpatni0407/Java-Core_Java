package com.sid.multithreading.coordination;

import java.util.concurrent.*;

/**
 * Bounded producer-consumer pipeline with a poison-pill shutdown signal.
 */
public class BlockingQueueProducerConsumerExample {
    public static void main(String[] a) throws InterruptedException {
        BlockingQueue<Integer> q = new ArrayBlockingQueue<>(4);
        int poison = -1;
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) q.put(i);
                q.put(poison);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    int n = q.take();
                    if (n == poison) break;
                    System.out.println("Consumed " + n);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }
}
package com.sid.data_structure.queue;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Problem: Demonstrate a thread-safe, non-blocking FIFO queue for concurrent
 * producers and consumers.
 *
 * Enqueue/dequeue are typically O(1). The queue is unbounded and does not
 * block when empty; poll returns null if no element is available.
 */
public class ConcurrentLinkedQueueExample {

    public static void main(String[] args) throws InterruptedException {
        Queue<String> events = new ConcurrentLinkedQueue<>();

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                String event = "Event-" + i;
                events.offer(event);
                System.out.println("Produced: " + event);
            }
        });

        Thread consumer = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                String event = events.poll();
                if (event != null) {
                    System.out.println("Consumed: " + event);
                } else if (!producer.isAlive()) {
                    break;
                } else {
                    Thread.yield();
                }
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("Remaining events: " + events.size());
    }
}

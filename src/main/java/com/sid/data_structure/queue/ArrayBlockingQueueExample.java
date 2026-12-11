package com.sid.data_structure.queue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * Problem: Demonstrate a bounded blocking queue for producer-consumer workflows.
 *
 * put/take may block when the queue is full/empty. offer/poll can be used for
 * non-blocking attempts. Queue capacity is fixed at construction.
 */
public class ArrayBlockingQueueExample {

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> workQueue = new ArrayBlockingQueue<>(2);

        Thread producer = new Thread(() -> {
            try {
                for (int task = 1; task <= 5; task++) {
                    workQueue.put(task);
                    System.out.println("Submitted task: " + task);
                }
                workQueue.put(-1); // Poison pill signals completion.
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    int task = workQueue.take();
                    if (task == -1) {
                        break;
                    }
                    System.out.println("Processed task: " + task);
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("Producer and consumer completed.");
    }
}

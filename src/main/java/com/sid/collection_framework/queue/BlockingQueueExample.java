package com.sid.collection_framework.queue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/** Demonstrates bounded/unbounded blocking queues used in producer-consumer systems. */
public class BlockingQueueExample {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<String> bounded = new ArrayBlockingQueue<>(2);
        bounded.put("task-1");
        bounded.put("task-2");
        System.out.println("ArrayBlockingQueue head: " + bounded.take());

        BlockingQueue<String> linked = new LinkedBlockingQueue<>();
        linked.offer("event-1");
        System.out.println("LinkedBlockingQueue: " + linked.take());

        BlockingQueue<Integer> priority = new PriorityBlockingQueue<>();
        priority.add(30);
        priority.add(10);
        priority.add(20);
        System.out.println("PriorityBlockingQueue poll order: "
                + priority.take() + ", " + priority.take() + ", " + priority.take());
    }
}

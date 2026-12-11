package com.sid.data_structure.queue;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Problem: Process elements according to priority rather than insertion order.
 *
 * PriorityQueue uses a min-heap by default. With a reverse comparator it can
 * behave as a max-priority queue. offer/poll/peek: O(log n)/O(log n)/O(1).
 * Iterating the queue does not guarantee priority order; repeatedly poll to
 * retrieve elements in priority order.
 */
public class PriorityQueueExample {

    public static void main(String[] args) {
        Queue<Integer> minPriorityQueue = new PriorityQueue<>();
        minPriorityQueue.offer(40);
        minPriorityQueue.offer(10);
        minPriorityQueue.offer(30);
        minPriorityQueue.offer(20);

        System.out.println("Min-priority queue (ascending poll order):");
        while (!minPriorityQueue.isEmpty()) {
            System.out.println(minPriorityQueue.poll());
        }

        Queue<Integer> maxPriorityQueue = new PriorityQueue<>(Comparator.reverseOrder());
        maxPriorityQueue.offer(40);
        maxPriorityQueue.offer(10);
        maxPriorityQueue.offer(30);
        maxPriorityQueue.offer(20);

        System.out.println("Max-priority queue (descending poll order):");
        while (!maxPriorityQueue.isEmpty()) {
            System.out.println(maxPriorityQueue.poll());
        }

        Queue<String> tasks = new PriorityQueue<>(
                Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        tasks.offer("Deploy");
        tasks.offer("Code");
        tasks.offer("Review");
        tasks.offer("Build");

        System.out.println("Tasks ordered by name length:");
        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }
    }
}

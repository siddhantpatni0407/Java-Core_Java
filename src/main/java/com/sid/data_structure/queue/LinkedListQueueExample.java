package com.sid.data_structure.queue;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Problem: Implement a basic FIFO queue using Java's LinkedList implementation.
 *
 * offer, poll, and peek are O(1) for LinkedList. Space complexity: O(n).
 * Prefer the Queue interface in variable declarations to keep implementation
 * details separate from the calling code.
 */
public class LinkedListQueueExample {

    public static void main(String[] args) {
        Queue<String> requests = new LinkedList<>();

        requests.offer("Request-101");
        requests.offer("Request-102");
        requests.offer("Request-103");

        System.out.println("Next request: " + requests.peek());

        while (!requests.isEmpty()) {
            System.out.println("Processing: " + requests.poll());
        }

        System.out.println("Queue empty: " + requests.isEmpty());
    }
}

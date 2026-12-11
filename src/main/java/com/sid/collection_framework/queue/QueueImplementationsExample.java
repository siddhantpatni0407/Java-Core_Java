package com.sid.collection_framework.queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

/** Demonstrates FIFO queues and priority-based queue ordering. */
public class QueueImplementationsExample {
    public static void main(String[] args) {
        Queue<String> linkedQueue = new LinkedList<>();
        linkedQueue.offer("first");
        linkedQueue.offer("second");
        linkedQueue.offer("third");
        System.out.println("FIFO head: " + linkedQueue.peek());
        System.out.println("FIFO removal: " + linkedQueue.poll());

        Queue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.addAll(java.util.List.of(40, 10, 30, 20));
        System.out.print("Priority order: ");
        while (!priorityQueue.isEmpty()) {
            System.out.print(priorityQueue.poll() + " ");
        }
        System.out.println();

        Queue<String> arrayDequeQueue = new ArrayDeque<>();
        arrayDequeQueue.offer("A");
        arrayDequeQueue.offer("B");
        System.out.println("ArrayDeque as Queue: " + arrayDequeQueue);
    }
}

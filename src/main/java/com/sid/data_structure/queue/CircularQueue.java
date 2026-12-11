package com.sid.data_structure.queue;

import java.util.NoSuchElementException;

/**
 * Problem: Implement a fixed-capacity circular queue.
 *
 * Enqueue: O(1); dequeue/peek: O(1); space: O(n).
 * The circular index calculation reuses slots freed by dequeue.
 */
public class CircularQueue {

    private final int[] elements;
    private int front;
    private int rear;
    private int size;

    public CircularQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        elements = new int[capacity];
    }

    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }
        elements[rear] = value;
        rear = (rear + 1) % elements.length;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        int value = elements[front];
        elements[front] = 0;
        front = (front + 1) % elements.length;
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return elements[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == elements.length;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue(3);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front: " + queue.peek());
        System.out.println("Removed: " + queue.dequeue());
        queue.enqueue(40); // Reuses the slot released by dequeue.

        while (!queue.isEmpty()) {
            System.out.println("Removed: " + queue.dequeue());
        }
    }
}

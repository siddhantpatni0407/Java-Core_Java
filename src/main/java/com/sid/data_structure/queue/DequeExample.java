package com.sid.data_structure.queue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Demonstrate a double-ended queue (Deque), which supports insertion
 * and removal at both the front and rear.
 *
 * ArrayDeque operations at both ends are amortized O(1); contains is O(n).
 * ArrayDeque does not permit null elements and is not thread-safe.
 */
public class DequeExample {

    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(20);
        deque.addFirst(10);
        deque.addLast(30);
        deque.offerLast(40);

        System.out.println("Deque: " + deque);
        System.out.println("First element: " + deque.peekFirst());
        System.out.println("Last element: " + deque.peekLast());

        System.out.println("Removed from front: " + deque.removeFirst());
        System.out.println("Removed from rear: " + deque.removeLast());
        System.out.println("Deque after removals: " + deque);

        // A Deque can also be used as a stack.
        Deque<String> stack = new ArrayDeque<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");

        System.out.println("Stack pop order:");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}

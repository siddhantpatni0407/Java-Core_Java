package com.sid.data_structure.stack;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Problem: Implement a resizable stack using an array.
 *
 * Push: O(1) amortized; pop/peek: O(1); space: O(n).
 */
public class ArrayStack {

    private int[] elements;
    private int size;

    public ArrayStack() {
        this(10);
    }

    public ArrayStack(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Initial capacity must be positive");
        }
        elements = new int[initialCapacity];
    }

    public void push(int value) {
        ensureCapacity();
        elements[size++] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        int value = elements[--size];
        elements[size] = 0;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }

    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(2);
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek());
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }
    }
}

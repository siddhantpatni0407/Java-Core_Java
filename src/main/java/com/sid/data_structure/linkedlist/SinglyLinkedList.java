package com.sid.data_structure.linkedlist;

import java.util.StringJoiner;

/**
 * Problem: Implement a singly linked list with insertion, deletion, search, and reversal.
 *
 * Average time complexity:
 * - addFirst: O(1)
 * - addLast: O(n)
 * - delete: O(n)
 * - search: O(n)
 * - reverse: O(n)
 * Space complexity: O(n)
 */
public class SinglyLinkedList {

    private static class Node {
        private final int data;
        private Node next;

        private Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = node;
        }
        size++;
    }

    public boolean delete(int value) {
        if (head == null) {
            return false;
        }
        if (head.data == value) {
            head = head.next;
            size--;
            return true;
        }

        Node current = head;
        while (current.next != null && current.next.data != value) {
            current = current.next;
        }
        if (current.next == null) {
            return false;
        }
        current.next = current.next.next;
        size--;
        return true;
    }

    public boolean contains(int value) {
        for (Node current = head; current != null; current = current.next) {
            if (current.data == value) {
                return true;
            }
        }
        return false;
    }

    public void reverse() {
        Node previous = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void display() {
        StringJoiner values = new StringJoiner(" -> ");
        for (Node current = head; current != null; current = current.next) {
            values.add(String.valueOf(current.data));
        }
        System.out.println(values.length() == 0 ? "Empty" : values + " -> null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addFirst(20);
        list.addFirst(10);
        list.addLast(30);
        list.addLast(40);

        System.out.print("Original list: ");
        list.display();

        System.out.println("Contains 30: " + list.contains(30));
        System.out.println("Deleted 20: " + list.delete(20));

        list.reverse();
        System.out.print("Reversed list: ");
        list.display();
        System.out.println("Size: " + list.size());
    }
}

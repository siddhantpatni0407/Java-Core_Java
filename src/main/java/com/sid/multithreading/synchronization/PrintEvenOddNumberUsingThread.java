package com.sid.multithreading.synchronization;

/** Prints numbers in order by coordinating odd and even threads with wait/notifyAll. */
public class PrintEvenOddNumberUsingThread {
    private final int maximum;
    private int number = 1;

    private PrintEvenOddNumberUsingThread(int maximum) {
        if (maximum < 1) throw new IllegalArgumentException("maximum must be positive");
        this.maximum = maximum;
    }

    private synchronized void print(boolean oddTurn) {
        while (number <= maximum) {
            while (number <= maximum && (number % 2 == 1) != oddTurn) {
                try {
                    wait();
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    notifyAll();
                    return;
                }
            }
            if (number <= maximum) {
                System.out.println(Thread.currentThread().getName() + ": " + number++);
                notifyAll();
            }
        }
        notifyAll();
    }

    public static void main(String[] args) throws InterruptedException {
        PrintEvenOddNumberUsingThread printer = new PrintEvenOddNumberUsingThread(20);
        Thread odd = new Thread(() -> printer.print(true), "Odd");
        Thread even = new Thread(() -> printer.print(false), "Even");
        odd.start();
        even.start();
        odd.join();
        even.join();
    }
}

package com.sid.multithreading.coordination;

import java.util.concurrent.CyclicBarrier;

/**
 * Coordinates a fixed number of participants at a common phase boundary.
 */
public class CyclicBarrierExample {
    public static void main(String[] a) {
        CyclicBarrier barrier = new CyclicBarrier(3, () -> System.out.println("All participants arrived"));
        for (int i = 1; i <= 3; i++) {
            int id = i;
            new Thread(() -> {
                try {
                    System.out.println("Preparing " + id);
                    barrier.await();
                    System.out.println("Continuing " + id);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }
    }
}
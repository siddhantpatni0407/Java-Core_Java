package com.sid.multithreading.coordination;

import java.util.concurrent.Phaser;

/**
 * Demonstrates multi-phase coordination among a dynamic set of participants.
 */
public class PhaserExample {
    public static void main(String[] args) {
        Phaser phaser = new Phaser(3);
        for (int i = 1; i <= 3; i++) {
            int id = i;
            new Thread(() -> {
                System.out.println("Task " + id + " phase 0");
                phaser.arriveAndAwaitAdvance();
                System.out.println("Task " + id + " phase 1");
                phaser.arriveAndDeregister();
            }).start();
        }
    }
}
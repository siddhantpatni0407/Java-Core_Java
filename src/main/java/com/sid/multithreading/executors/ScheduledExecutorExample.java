package com.sid.multithreading.executors;

import java.util.concurrent.*;

/**
 * Schedules delayed and periodic work using ScheduledExecutorService.
 */
public class ScheduledExecutorExample {
    public static void main(String[] a) throws InterruptedException {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.schedule(() -> System.out.println("Delayed task"), 1, TimeUnit.SECONDS);
        ScheduledFuture<?> periodic = scheduler.scheduleAtFixedRate(() -> System.out.println("Periodic task"), 0, 1, TimeUnit.SECONDS);
        scheduler.schedule(() -> {
            periodic.cancel(false);
            scheduler.shutdown();
        }, 4, TimeUnit.SECONDS);
        scheduler.awaitTermination(6, TimeUnit.SECONDS);
    }
}
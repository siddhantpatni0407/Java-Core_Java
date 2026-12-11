package com.sid.java17.features.concurrency;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * Java 9: delayedExecutor, completeOnTimeout and orTimeout.
 */
public class CompletableFutureEnhancementsExample {
    public static void main(String[] args) {
        CompletableFuture.runAsync(
                () -> System.out.println("Executed after a delay"),
                CompletableFuture.delayedExecutor(100, TimeUnit.MILLISECONDS)).join();

        CompletableFuture<String> fallback = new CompletableFuture<>();
        fallback.completeOnTimeout("Fallback response", 50, TimeUnit.MILLISECONDS);
        System.out.println(fallback.join());

        CompletableFuture<String> timeout = new CompletableFuture<>();
        timeout.orTimeout(50, TimeUnit.MILLISECONDS)
                .exceptionally(error -> "Timed out: " + error.getClass().getSimpleName())
                .thenAccept(System.out::println)
                .join();
    }
}

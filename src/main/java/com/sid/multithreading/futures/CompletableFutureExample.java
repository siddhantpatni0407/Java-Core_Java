package com.sid.multithreading.futures;

import java.util.concurrent.CompletableFuture;

/**
 * Demonstrates asynchronous stages, transformation and exception recovery.
 */
public class CompletableFutureExample {
    public static void main(String[] a) {
        CompletableFuture<String> result = CompletableFuture.supplyAsync(() -> "java")
                .thenApply(String::toUpperCase)
                .thenApply(s -> "Result: " + s)
                .exceptionally(e -> "Recovered: " + e.getMessage());
        System.out.println(result.join());
    }
}
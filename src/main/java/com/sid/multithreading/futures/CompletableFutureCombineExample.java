package com.sid.multithreading.futures;

import java.util.concurrent.CompletableFuture;

/**
 * Combines independent asynchronous computations and waits for all results.
 */
public class CompletableFutureCombineExample {
    public static void main(String[] a) {
        CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> 1200), shipping = CompletableFuture.supplyAsync(() -> 100);
        System.out.println("Total: " + price.thenCombine(shipping, Integer::sum).join());
        CompletableFuture.allOf(price, shipping).join();
        System.out.println("Both tasks completed");
    }
}
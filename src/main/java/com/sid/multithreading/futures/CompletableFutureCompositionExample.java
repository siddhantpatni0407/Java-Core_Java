package com.sid.multithreading.futures;

import java.util.concurrent.CompletableFuture;

/**
 * Demonstrates dependent asynchronous stages with thenCompose(), combining
 * independent work with thenCombine(), and recovering from failures.
 *
 * thenCompose() flattens a future returned by a later asynchronous operation;
 * thenCombine() combines results from two independent futures.
 */
public class CompletableFutureCompositionExample {

    private static CompletableFuture<Integer> fetchPrice() {
        return CompletableFuture.supplyAsync(() -> 1_200);
    }

    private static CompletableFuture<Integer> fetchTax(int price) {
        return CompletableFuture.supplyAsync(() -> price * 18 / 100);
    }

    public static void main(String[] args) {
        CompletableFuture<Integer> total = fetchPrice()
                .thenCompose(price -> fetchTax(price)
                        .thenApply(tax -> price + tax));

        CompletableFuture<Integer> shipping = CompletableFuture.supplyAsync(() -> 100);

        Integer payable = total.thenCombine(shipping, Integer::sum)
                .exceptionally(error -> {
                    System.err.println("Calculation failed: " + error.getMessage());
                    return 0;
                })
                .join();

        System.out.println("Final amount: " + payable);
    }
}

package com.sid.java21.features.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Retains the original Fibonacci demonstration using virtual threads.
 */
public class VirtualThreadFibonacci {
    public static void main(String[] args) throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<Integer>> results = new ArrayList<>();
            for (int i = 1; i <= 10; i++) {
                int n = i;
                results.add(executor.submit(() -> fib(n)));
            }
            for (int i = 0; i < results.size(); i++)
                System.out.println("Fib(" + (i + 1) + ") = " + results.get(i).get());
        }
    }

    public static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }
}
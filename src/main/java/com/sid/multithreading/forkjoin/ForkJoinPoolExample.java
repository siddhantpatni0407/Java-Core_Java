package com.sid.multithreading.forkjoin;

import java.util.concurrent.*;

/**
 * Parallel sum using RecursiveTask and ForkJoinPool work stealing.
 */
public class ForkJoinPoolExample {
    static class SumTask extends RecursiveTask<Long> {
        final int[] values;
        final int start, end;

        SumTask(int[] v, int s, int e) {
            values = v;
            start = s;
            end = e;
        }

        protected Long compute() {
            if (end - start <= 1000) {
                long sum = 0;
                for (int i = start; i < end; i++) sum += values[i];
                return sum;
            }
            int mid = (start + end) / 2;
            SumTask left = new SumTask(values, start, mid), right = new SumTask(values, mid, end);
            left.fork();
            return right.compute() + left.join();
        }
    }

    public static void main(String[] a) {
        int[] v = new int[100000];
        for (int i = 0; i < v.length; i++) v[i] = i + 1;
        try (ForkJoinPool p = new ForkJoinPool()) {
            System.out.println(p.invoke(new SumTask(v, 0, v.length)));
        }
    }
}
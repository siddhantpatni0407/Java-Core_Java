package com.sid.interview_questions;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Problem: A person can climb either 1 or 2 steps at a time.
 * Find the total number of ways to reach the top and print every sequence.
 *
 * For n = 4, the five sequences are:
 * [1, 1, 1, 1], [1, 1, 2], [1, 2, 1], [2, 1, 1], [2, 2].
 */
public class ClimbingStairs {

    public static void main(String[] args) {
        int numberOfSteps = 4;

        System.out.println("All possible combinations:");
        findAllWays(numberOfSteps).forEach(System.out::println);

        System.out.println("\nCount using recursion: "
                + countWaysUsingRecursion(numberOfSteps));
        System.out.println("Count using memoization: "
                + countWaysUsingMemoization(numberOfSteps));
        System.out.println("Count using tabulation: "
                + countWaysUsingTabulation(numberOfSteps));
        System.out.println("Count using optimized DP: "
                + countWaysOptimized(numberOfSteps));
        System.out.println("Count using Java Streams: "
                + countWaysUsingStreams(numberOfSteps));
    }

    /**
     * Generates every ordered sequence of 1-step and 2-step moves.
     * The returned list contains one empty sequence when numberOfSteps is 0.
     */
    public static List<List<Integer>> findAllWays(int numberOfSteps) {
        validateSteps(numberOfSteps);

        List<List<Integer>> result = new ArrayList<>();
        generateCombinations(numberOfSteps, new ArrayList<>(), result);
        return result;
    }

    private static void generateCombinations(
            int remainingSteps,
            List<Integer> currentCombination,
            List<List<Integer>> result) {

        if (remainingSteps == 0) {
            result.add(new ArrayList<>(currentCombination));
            return;
        }

        // Choose a 1-step move.
        currentCombination.add(1);
        generateCombinations(remainingSteps - 1, currentCombination, result);
        currentCombination.remove(currentCombination.size() - 1);

        // Choose a 2-step move when at least two steps remain.
        if (remainingSteps >= 2) {
            currentCombination.add(2);
            generateCombinations(remainingSteps - 2, currentCombination, result);
            currentCombination.remove(currentCombination.size() - 1);
        }
    }

    /**
     * Approach 1: Plain recursion.
     * Time: O(2^n), Space: O(n) recursion stack.
     */
    public static long countWaysUsingRecursion(int numberOfSteps) {
        validateCountInput(numberOfSteps);
        return countRecursively(numberOfSteps);
    }

    private static long countRecursively(int steps) {
        if (steps == 0 || steps == 1) {
            return 1;
        }

        return countRecursively(steps - 1) + countRecursively(steps - 2);
    }

    /**
     * Approach 2: Top-down dynamic programming (memoization).
     * Time: O(n), Space: O(n) for the memo array and recursion stack.
     */
    public static long countWaysUsingMemoization(int numberOfSteps) {
        validateCountInput(numberOfSteps);

        long[] memo = new long[numberOfSteps + 1];
        return countWithMemoization(numberOfSteps, memo);
    }

    private static long countWithMemoization(int steps, long[] memo) {
        if (steps == 0 || steps == 1) {
            return 1;
        }

        if (memo[steps] != 0) {
            return memo[steps];
        }

        memo[steps] = countWithMemoization(steps - 1, memo)
                + countWithMemoization(steps - 2, memo);

        return memo[steps];
    }

    /**
     * Approach 3: Bottom-up dynamic programming (tabulation).
     * Time: O(n), Space: O(n).
     */
    public static long countWaysUsingTabulation(int numberOfSteps) {
        validateCountInput(numberOfSteps);

        if (numberOfSteps <= 1) {
            return 1;
        }

        long[] dp = new long[numberOfSteps + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int steps = 2; steps <= numberOfSteps; steps++) {
            dp[steps] = dp[steps - 1] + dp[steps - 2];
        }

        return dp[numberOfSteps];
    }

    /**
     * Approach 4: Space-optimized dynamic programming.
     * Time: O(n), Space: O(1).
     */
    public static long countWaysOptimized(int numberOfSteps) {
        validateCountInput(numberOfSteps);

        if (numberOfSteps <= 1) {
            return 1;
        }

        long twoStepsBack = 1;
        long oneStepBack = 1;

        for (int steps = 2; steps <= numberOfSteps; steps++) {
            long current = oneStepBack + twoStepsBack;
            twoStepsBack = oneStepBack;
            oneStepBack = current;
        }

        return oneStepBack;
    }

    /**
     * Approach 5: Java Stream API using a lazily generated Fibonacci sequence.
     * Time: O(n), Space: O(1) auxiliary space (sequential stream).
     *
     * Each stream element stores the counts for the current and next step.
     */
    public static long countWaysUsingStreams(int numberOfSteps) {
        validateCountInput(numberOfSteps);

        return Stream.iterate(
                        new long[]{1L, 1L},
                        pair -> new long[]{pair[1], pair[0] + pair[1]})
                .skip(numberOfSteps)
                .findFirst()
                .orElseThrow()[0];
    }

    private static void validateSteps(int numberOfSteps) {
        if (numberOfSteps < 0) {
            throw new IllegalArgumentException(
                    "Number of steps cannot be negative");
        }
    }

    private static void validateCountInput(int numberOfSteps) {
        validateSteps(numberOfSteps);

        // F(93) exceeds the maximum value of a signed Java long.
        if (numberOfSteps > 91) {
            throw new IllegalArgumentException(
                    "Number of steps must be 91 or less to avoid long overflow");
        }
    }
}

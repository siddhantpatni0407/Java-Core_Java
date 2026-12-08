package com.sid.interview_questions;

import java.util.stream.IntStream;

/**
 * Problem: Find Maximum Profit from Stock Prices
 * <p>
 * Given an array of stock prices on consecutive days,
 * find the maximum profit by performing at most one
 * buy and one sell transaction.
 * <p>
 * Buying must happen before selling.
 * <p>
 * Example:
 * Input:  [7, 1, 5, 3, 6, 4]
 * Output: 5
 * <p>
 * Buy at 1 and sell at 6.
 */
public class StockMaximumProfit {

    /**
     * Approach 1: Traditional Java
     * <p>
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static int getMaxProfit(int[] stockPrices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : stockPrices) {
            minPrice = Math.min(minPrice, price);
            int profit = price - minPrice;
            maxProfit = Math.max(maxProfit, profit);
        }
        return maxProfit;
    }

    /**
     * Approach 2: Java 8 Streams
     * <p>
     * Compare every selling day with all previous buying days.
     * <p>
     * Time Complexity: O(n^2)
     * Space Complexity: O(1) auxiliary space
     */
    public static int getMaxProfitUsingStreams(int[] stockPrices) {
        return IntStream.range(0, stockPrices.length)
                .map(sellDay ->
                        IntStream.range(0, sellDay)
                                .map(buyDay ->
                                        stockPrices[sellDay] -
                                                stockPrices[buyDay])
                                .max()
                                .orElse(0))
                .max()
                .orElse(0);
    }

    public static void main(String[] args) {
        int[] stockPrices = {7, 1, 5, 3, 6, 4};

        // Approach 1: Traditional Java
        int maxProfit = getMaxProfit(stockPrices);
        System.out.println(
                "Maximum Profit (Traditional): " + maxProfit);

        // Approach 2: Java 8 Streams
        int streamMaxProfit =
                getMaxProfitUsingStreams(stockPrices);
        System.out.println(
                "Maximum Profit (Java 8 Streams): " + streamMaxProfit);
    }
}

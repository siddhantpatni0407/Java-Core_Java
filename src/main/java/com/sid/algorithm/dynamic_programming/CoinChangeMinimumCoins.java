package com.sid.algorithm.dynamic_programming;

import java.util.Arrays;

/** Minimum number of coins for an amount; returns -1 when no combination exists. */
public class CoinChangeMinimumCoins {
    public static int minimumCoins(int[] coins, int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int current = 1; current <= amount; current++) {
            for (int coin : coins) {
                if (coin <= 0) throw new IllegalArgumentException("Coin values must be positive");
                if (coin <= current) dp[current] = Math.min(dp[current], dp[current - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(minimumCoins(new int[]{1, 2, 5}, 11)); // 3
    }
}

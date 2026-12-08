package com.sid.hackerrank;

/**
 * Determines whether N can be expressed as the sum of exactly K prime numbers.
 * Dynamic programming avoids relying on unproven shortcuts for two-prime sums.
 */
public class SumOfKPrimeNumbers {

    public static boolean isSumOfKPrimes(int n, int k) {
        if (n < 0 || k < 0) {
            return false;
        }
        if (k == 0) {
            return n == 0;
        }
        if (n < 2 * k) {
            return false;
        }

        boolean[] prime = sieve(n);
        boolean[][] dp = new boolean[k + 1][n + 1];
        dp[0][0] = true;

        for (int count = 1; count <= k; count++) {
            for (int sum = 2; sum <= n; sum++) {
                for (int p = 2; p <= sum; p++) {
                    if (prime[p] && dp[count - 1][sum - p]) {
                        dp[count][sum] = true;
                        break;
                    }
                }
            }
        }
        return dp[k][n];
    }

    private static boolean[] sieve(int limit) {
        boolean[] prime = new boolean[limit + 1];
        if (limit >= 2) {
            java.util.Arrays.fill(prime, 2, limit + 1, true);
        }
        for (int p = 2; p <= limit / p; p++) {
            if (prime[p]) {
                for (int multiple = p * p; multiple <= limit; multiple += p) {
                    prime[multiple] = false;
                }
            }
        }
        return prime;
    }

    public static void main(String[] args) {
        int n = 10;
        int k = 2;
        System.out.println(isSumOfKPrimes(n, k) ? "Yes" : "No");
    }
}

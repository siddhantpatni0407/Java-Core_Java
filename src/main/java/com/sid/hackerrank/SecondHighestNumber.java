package com.sid.hackerrank;

import java.util.Scanner;

/**
 * HackerRank-style: Second Highest Distinct Number (multiple test cases).
 *
 * Input format:
 * First line: number of test cases T.
 * For each test case:
 *   - First line: array size N.
 *   - Next line(s): N integers (multiline input is supported).
 *
 * Output:
 * Print the second-highest DISTINCT value for each test case.
 * Print -1 when fewer than two distinct values exist.
 *
 * Sample Input:
 * 3
 * 5
 * 10 20 30 40 50
 * 4
 * 10 40
 * 20 40
 * 3
 * 5 5 5
 *
 * Sample Output:
 * 40
 * 20
 * -1
 *
 * Approach: One pass, tracking the largest and second-largest distinct values.
 *
 * Time Complexity: O(N) per test case.
 * Space Complexity: O(1) auxiliary space.
 */
public class SecondHighestNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int testCases = sc.nextInt();

        while (testCases-- > 0) {
            int n = sc.nextInt();

            int[] numbers = new int[n];
            for (int i = 0; i < n; i++) {
                numbers[i] = sc.nextInt();
            }

            System.out.println(findSecondHighest(numbers));
        }

        sc.close();
    }

    public static int findSecondHighest(int[] numbers) {
        if (numbers == null || numbers.length < 2) {
            return -1;
        }

        Integer highest = null;
        Integer secondHighest = null;

        for (int number : numbers) {
            if (highest == null || number > highest) {
                secondHighest = highest;
                highest = number;
            } else if (number < highest
                    && (secondHighest == null || number > secondHighest)) {
                secondHighest = number;
            }
        }

        return secondHighest == null ? -1 : secondHighest;
    }
}

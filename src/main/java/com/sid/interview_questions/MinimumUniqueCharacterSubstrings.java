package com.sid.interview_questions;

/**
 * Problem: Minimum Number of Substrings With Unique Characters
 *
 * Given a string S containing only lowercase English letters, split S into
 * the minimum number of contiguous substrings such that no character occurs
 * more than once in any substring.
 *
 * Examples:
 * world -> 1       ("world")
 * dddd  -> 4       ("d", "d", "d", "d")
 * cycle -> 2       ("cy", "cle")
 * abba  -> 2       ("ab", "ba")
 *
 * Approach:
 * Greedily extend the current substring while its characters remain unique.
 * When the next character has already appeared in the current substring,
 * start a new substring at that character.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1), because the tracking array has a fixed size of 26.
 *
 * Constraints:
 * - 1 <= S.length() <= 1,000,000
 * - S contains only lowercase English letters ('a' to 'z').
 *
 * @author Siddhant Patni
 */
public class MinimumUniqueCharacterSubstrings {

    public int solution(String S) {
        boolean[] seen = new boolean[26];
        int substringCount = 1;

        for (int i = 0; i < S.length(); i++) {
            int index = S.charAt(i) - 'a';

            if (seen[index]) {
                substringCount++;
                seen = new boolean[26];
            }

            seen[index] = true;
        }

        return substringCount;
    }

    public static void main(String[] args) {
        MinimumUniqueCharacterSubstrings solution =
                new MinimumUniqueCharacterSubstrings();

        String[] inputs = {"world", "dddd", "cycle", "abba", "abacdec"};
        int[] expected = {1, 4, 2, 2, 3};

        for (int i = 0; i < inputs.length; i++) {
            int actual = solution.solution(inputs[i]);
            System.out.printf(
                    "Input: %-10s Expected: %d Actual: %d%n",
                    inputs[i], expected[i], actual
            );
        }
    }
}

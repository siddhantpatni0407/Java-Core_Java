package com.sid.interview_questions;

/**
 * Write a program and also explain the solution line by line and approach that returns the longest
 * substring containing no repeated characters.
 * Examples:
 * "abcabcbb" → "abc" (length 3)
 * "bbbbb" → "b" (length 1)
 * "pwwkew" → "wke" (length 3)
 */

import java.util.*;
import java.util.stream.IntStream;

/**
 * @author Siddhant Patni
 */
public class LongestSubstringWithoutRepeatingCharacters {

    // =====================================================
    // APPROACH 1: BRUTE FORCE - NESTED LOOPS
    // Time Complexity: O(n^3)
    // Space Complexity: O(n)
    // =====================================================

    public static String approach1BruteForce(String str) {

        if (str == null || str.isEmpty()) {
            return "";
        }

        String longest = "";

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j <= str.length(); j++) {

                String substring = str.substring(i, j);

                if (hasUniqueCharacters(substring)
                        && substring.length() > longest.length()) {

                    longest = substring;
                }
            }
        }

        return longest;
    }

    private static boolean hasUniqueCharacters(String str) {

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    return false;
                }
            }
        }

        return true;
    }


    // =====================================================
    // APPROACH 2: BRUTE FORCE - HASHSET
    // Time Complexity: O(n^2) expected
    // Space Complexity: O(n)
    // =====================================================

    public static String approach2HashSetBruteForce(String str) {

        if (str == null || str.isEmpty()) {
            return "";
        }

        String longest = "";

        for (int i = 0; i < str.length(); i++) {

            Set<Character> set = new HashSet<>();

            for (int j = i; j < str.length(); j++) {

                char ch = str.charAt(j);

                if (!set.add(ch)) {
                    break;
                }

                if (j - i + 1 > longest.length()) {
                    longest = str.substring(i, j + 1);
                }
            }
        }

        return longest;
    }


    // =====================================================
    // APPROACH 3: SLIDING WINDOW - HASHSET
    // Time Complexity: O(n) expected
    // Space Complexity: O(min(n, character set size))
    // =====================================================

    public static String approach3SlidingWindowHashSet(String str) {

        if (str == null || str.isEmpty()) {
            return "";
        }

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;
        int startIndex = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            while (set.contains(ch)) {

                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);

            int currentLength = right - left + 1;

            if (currentLength > maxLength) {

                maxLength = currentLength;
                startIndex = left;
            }
        }

        return str.substring(startIndex, startIndex + maxLength);
    }


    // =====================================================
    // APPROACH 4: SLIDING WINDOW - HASHMAP
    // Time Complexity: O(n) expected
    // Space Complexity: O(min(n, character set size))
    // RECOMMENDED APPROACH
    // =====================================================

    public static String approach4SlidingWindowHashMap(String str) {

        if (str == null || str.isEmpty()) {
            return "";
        }

        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;
        int startIndex = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            if (map.containsKey(ch)) {

                left = Math.max(left, map.get(ch) + 1);
            }

            map.put(ch, right);

            int currentLength = right - left + 1;

            if (currentLength > maxLength) {

                maxLength = currentLength;
                startIndex = left;
            }
        }

        return str.substring(startIndex, startIndex + maxLength);
    }


    // =====================================================
    // APPROACH 5: SLIDING WINDOW - CHARACTER ARRAY
    // Time Complexity: O(n)
    // Space Complexity: O(1) for fixed ASCII character set
    // =====================================================

    public static String approach5CharacterArray(String str) {

        if (str == null || str.isEmpty()) {
            return "";
        }

        int[] lastSeen = new int[128];

        Arrays.fill(lastSeen, -1);

        int left = 0;
        int maxLength = 0;
        int startIndex = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            if (ch >= 128) {
                throw new IllegalArgumentException(
                        "Only ASCII characters are supported"
                );
            }

            if (lastSeen[ch] >= left) {

                left = lastSeen[ch] + 1;
            }

            lastSeen[ch] = right;

            int currentLength = right - left + 1;

            if (currentLength > maxLength) {

                maxLength = currentLength;
                startIndex = left;
            }
        }

        return str.substring(startIndex, startIndex + maxLength);
    }


    // =====================================================
    // APPROACH 6: JAVA 8 STREAM API
    // Time Complexity: O(n^3) worst case
    // =====================================================

    static class Candidate {

        private final String value;
        private final int startIndex;

        Candidate(String value, int startIndex) {

            this.value = value;
            this.startIndex = startIndex;
        }

        public String getValue() {
            return value;
        }

        public int getStartIndex() {
            return startIndex;
        }
    }

    public static String approach6Java8Stream(String str) {

        if (str == null || str.isEmpty()) {
            return "";
        }

        return IntStream.range(0, str.length())
                .boxed()
                .flatMap(start ->
                        IntStream.range(start + 1, str.length() + 1)
                                .mapToObj(end ->
                                        new Candidate(
                                                str.substring(start, end),
                                                start
                                        )
                                )
                )
                .filter(candidate ->
                        candidate.getValue().length() ==
                                candidate.getValue()
                                        .chars()
                                        .distinct()
                                        .count()
                )
                .max(
                        Comparator
                                .comparingInt(
                                        (Candidate c) -> c.getValue().length()
                                )
                                .thenComparingInt(
                                        c -> -c.getStartIndex()
                                )
                )
                .map(Candidate::getValue)
                .orElse("");
    }


    // =====================================================
    // MAIN METHOD - EXECUTE ALL APPROACHES
    // =====================================================

    public static void main(String[] args) {

        String[] inputs = {
                "abcabcbb",
                "bbbbb",
                "pwwkew",
                "abcdef",
                "abba",
                "aabbcc",
                "",
                " "
        };

        for (String input : inputs) {

            System.out.println("\nInput: [" + input + "]");

            System.out.println(
                    "Approach 1 - Brute Force: "
                            + approach1BruteForce(input)
            );

            System.out.println(
                    "Approach 2 - HashSet Brute Force: "
                            + approach2HashSetBruteForce(input)
            );

            System.out.println(
                    "Approach 3 - Sliding Window HashSet: "
                            + approach3SlidingWindowHashSet(input)
            );

            System.out.println(
                    "Approach 4 - Sliding Window HashMap: "
                            + approach4SlidingWindowHashMap(input)
            );

            System.out.println(
                    "Approach 5 - Character Array: "
                            + approach5CharacterArray(input)
            );

            System.out.println(
                    "Approach 6 - Java 8 Streams: "
                            + approach6Java8Stream(input)
            );
        }
    }
}

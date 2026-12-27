package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 49 - Group Anagrams
 *
 * Problem definition:
 * Group words that are anagrams of one another into collections.
 *
 * Input:
 * An array of strings strs.
 *
 * Expected output:
 * Return a list of groups where each group contains words that are anagrams.
 *
 * Rules and constraints:
 * Anagrams contain the same characters with the same frequencies, regardless of order. Result group order does not matter.
 *
 * Example:
 * strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 * [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]].
 *
 * Solution overview:
 * Create a canonical key for each word, such as its sorted characters, and group using a hash map. O(N*K log K) time for N words of max length K.
 *
 * Problem link:
 * https://leetcode.com/problems/group-anagrams/
 */
public class GroupAnagrams_49 {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        if (strs == null)
            return new ArrayList<>();
        for (String word : strs) {
            if (word == null) {
                throw new IllegalArgumentException("Words must not be null");
            }
            char[] characters = word.toCharArray();
            Arrays.sort(characters);
            String key = new String(characters);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        System.out.println(new GroupAnagrams_49().groupAnagrams(new String[]{
            "eat",
            "tea",
            "tan",
            "ate",
            "nat",
            "bat"
        }
        ));
    }
}

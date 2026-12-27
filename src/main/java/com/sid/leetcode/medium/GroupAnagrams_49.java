package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 49 - Group Anagrams.
 * Sorts the characters of each word to create a canonical map key.
 * LinkedHashMap preserves the order in which groups are first discovered.
 *
 * Time: O(N * K log K), Space: O(N * K) for the grouped result and keys.
 */
public class GroupAnagrams_49 {

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        if (strs == null) return new ArrayList<>();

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
        System.out.println(new GroupAnagrams_49()
                .groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
}

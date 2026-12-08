package com.sid.hackerrank;
import java.util.HashMap;
import java.util.Map;

/** HackerRank: Sherlock and Anagrams. Counts unordered anagrammatic substring pairs. */
public class SherlockAndAnagrams {
    public static int countAnagrammaticPairs(String value) {
        if (value == null) throw new IllegalArgumentException("Input must not be null");
        Map<String, Integer> seen = new HashMap<>();
        int pairs = 0;
        for (int start = 0; start < value.length(); start++) {
            int[] counts = new int[26];
            for (int end = start; end < value.length(); end++) {
                char ch = value.charAt(end);
                if (ch < 'a' || ch > 'z')
                    throw new IllegalArgumentException("Input must contain lowercase a-z characters");
                counts[ch - 'a']++;
                String key = signature(counts);
                int previous = seen.getOrDefault(key, 0);
                pairs += previous;
                seen.put(key, previous + 1);
            }
        }
        return pairs;
    }

    private static String signature(int[] counts) {
        StringBuilder key = new StringBuilder();
        for (int count : counts) key.append('#').append(count);
        return key.toString();
    }

    public static void main(String[] args) {
        System.out.println(countAnagrammaticPairs("abba")); // 4
        System.out.println(countAnagrammaticPairs("abcd")); // 0
    }
}

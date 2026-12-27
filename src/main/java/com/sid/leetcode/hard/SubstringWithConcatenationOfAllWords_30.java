package com.sid.leetcode.hard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 30 - Substring with Concatenation of All Words
 *
 * Problem definition:
 * Find every starting index in a string where a contiguous segment consists of all supplied words concatenated in any order.
 *
 * Input:
 * A string s and an array words containing one or more words of equal length.
 *
 * Expected output:
 * Return all valid starting indices in ascending order.
 *
 * Rules and constraints:
 * Each word must appear with exactly its required multiplicity. The concatenated segment contains no extra characters between words; words all have the same positive length.
 *
 * Example:
 * s = "barfoothefoobarman", words = ["foo", "bar"]
 * [0, 9].
 *
 * Solution overview:
 * Use a word-aligned sliding window and frequency maps to maintain the required word multiset. O(N * wordLength) average time, with O(U) map space.
 *
 * Problem link:
 * https://leetcode.com/problems/substring-with-concatenation-of-all-words/
 */
public class SubstringWithConcatenationOfAllWords_30 {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0 || words[0].isEmpty()) {
            return result;
        }
        int wordLength = words[0].length();
        int wordCount = words.length;
        int totalLength = wordLength * wordCount;
        if (s.length() < totalLength) {
            return result;
        }
        Map<String, Integer> required = new HashMap<>();
        for (String word : words) {
            if (word == null || word.length() != wordLength) {
                throw new IllegalArgumentException("Words must be non-null and have equal length");
            }
            required.merge(word, 1, Integer::sum);
        }
        for (int offset = 0; offset < wordLength; offset++) {
            int left = offset;
            int matchedWords = 0;
            Map<String, Integer> window = new HashMap<>();
            for (int right = offset; right + wordLength <= s.length(); right += wordLength) {
                String word = s.substring(right, right + wordLength);
                if (!required.containsKey(word)) {
                    window.clear();
                    matchedWords = 0;
                    left = right + wordLength;
                    continue;
                }
                window.merge(word, 1, Integer::sum);
                matchedWords++;
                while (window.get(word) > required.get(word)) {
                    String leftWord = s.substring(left, left + wordLength);
                    window.put(leftWord, window.get(leftWord) - 1);
                    matchedWords--;
                    left += wordLength;
                }
                if (matchedWords == wordCount) {
                    result.add(left);
                    String leftWord = s.substring(left, left + wordLength);
                    window.put(leftWord, window.get(leftWord) - 1);
                    matchedWords--;
                    left += wordLength;
                }
            }
        }
        // Different offsets are processed separately; return indices in ascending order.
        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(new SubstringWithConcatenationOfAllWords_30().findSubstring("barfoothefoobarman", new String[]{
            "foo",
            "bar"
        }
        ));
        // [0, 9]
    }
}

package com.sid.leetcode.hard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 30 - Substring with Concatenation of All Words.
 * Uses a sliding window for each word-length offset, maintaining word
 * frequencies so each window contains exactly the requested multiset.
 *
 * Time: O(N * wordLength) average, Space: O(U), where U is unique words.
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
        System.out.println(new SubstringWithConcatenationOfAllWords_30()
                .findSubstring("barfoothefoobarman", new String[]{"foo", "bar"})); // [0, 9]
    }
}

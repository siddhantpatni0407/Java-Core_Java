package com.sid.leetcode.hard;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 68 - Text Justification
 *
 * Problem definition:
 * Format a sequence of words into lines of exactly maxWidth characters using full justification.
 *
 * Input:
 * An array of words and an integer maxWidth.
 *
 * Expected output:
 * Return the formatted text as a list of strings, with each line having length maxWidth.
 *
 * Rules and constraints:
 * Pack as many words as possible into each line. Distribute spaces as evenly as possible; when gaps differ, left gaps receive more spaces. The final line is left-justified, and a line containing one word is also left-justified.
 *
 * Example:
 * words = ["This", "is", "an", "example", "of", "text", "justification."], maxWidth = 16
 * ["This    is    an", "example  of text", "justification.  "].
 *
 * Solution overview:
 * Greedily select words for each line, then calculate and distribute the required spaces. O(total characters plus output size) time and O(output size) space.
 *
 * Problem link:
 * https://leetcode.com/problems/text-justification/
 */
public class TextJustification_68 {
    public List<String> fullJustify(String[] words, int maxWidth) {
        if (words == null || maxWidth < 0)
            throw new IllegalArgumentException("Invalid input");
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < words.length) {
            int j = i + 1, letters = words[i].length();
            while (j < words.length && letters + words[j].length() + (j - i) <= maxWidth) {
                letters += words[j].length();
                j++;
            }
            int gaps = j - i - 1;
            StringBuilder line = new StringBuilder();
            if (j == words.length || gaps == 0) {
                for (int k = i; k < j; k++) {
                    if (k > i)
                        line.append(' ');
                    line.append(words[k]);
                } while (line.length() < maxWidth)
                    line.append(' ');
            } else {
                int spaces = maxWidth - letters, each = spaces / gaps, extra = spaces % gaps;
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int count = each + (k - i < extra ? 1 : 0);
                        line.append(" ".repeat(count));
                    }
                }
            }
            result.add(line.toString());
            i = j;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(new TextJustification_68().fullJustify(new String[]{
            "This",
            "is",
            "an",
            "example",
            "of",
            "text",
            "justification."
        }, 16));
    }
}

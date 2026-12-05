/**
 * This program finds the first occurrence of a non-repeating character in a given string.
 * Example:
 * Input  : "aabbcdec"
 * Output : 'd'
 * <p>
 * Approach:
 * 1. Use a LinkedHashMap to count the frequency of each character while maintaining the order.
 * 2. Traverse the LinkedHashMap to find the first character with a frequency of 1.
 */

package com.sid.interview_questions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {

    // Approach 1: Using LinkedHashMap
    // Time: O(n), Space: O(k)
    public static Character findUsingLinkedHashMap(String str) {

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    // Approach 2: Using Character Frequency Array
    // Time: O(n), Space: O(1) for ASCII characters
    public static Character findUsingArray(String str) {

        int[] frequency = new int[256];

        for (char ch : str.toCharArray()) {
            frequency[ch]++;
        }

        for (char ch : str.toCharArray()) {
            if (frequency[ch] == 1) {
                return ch;
            }
        }

        return null;
    }

    // Approach 3: Using indexOf() and lastIndexOf()
    // Time: O(n^2), Space: O(1)
    public static Character findUsingIndexOf(String str) {

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                return ch;
            }
        }

        return null;
    }

    // Approach 4: Using Java 8 Stream API
    // Time: O(n), Space: O(k)
    public static Character findUsingStream(String str) {

        Map<Character, Long> map = str.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ));

        return map.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public static void main(String[] args) {

        String str = "abachchchz";

        System.out.println("Approach 1 - LinkedHashMap: "
                + findUsingLinkedHashMap(str));

        System.out.println("Approach 2 - Character Array: "
                + findUsingArray(str));

        System.out.println("Approach 3 - indexOf: "
                + findUsingIndexOf(str));

        System.out.println("Approach 4 - Java 8 Stream: "
                + findUsingStream(str));
    }

}
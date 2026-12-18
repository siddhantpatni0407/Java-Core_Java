package com.sid.interview_questions;

import java.util.Arrays;
import java.util.Stack;
import java.util.stream.Collectors;

/*
 * Problem: Reverse Each Word Without Changing Word Order
 *
 * Given a string containing words separated by spaces, reverse the characters
 * of every word while keeping the original order of the words unchanged.
 *
 * Input:
 * Java Spring Boot
 *
 * Expected Output:
 * avaJ gnirpS tooB
 *
 * Requirements:
 * 1. Reverse each word independently.
 * 2. Do not change the order of words.
 * 3. Preserve spaces, including repeated and leading/trailing spaces, in the
 *    approaches that tokenize by a literal space.
 *
 * Approaches demonstrated:
 * 1. StringBuilder for each word.
 * 2. Two pointers for each word.
 * 3. Java 8 Stream API.
 * 4. Character array scan (no split; preserves all whitespace characters).
 * 5. Stack.
 * 6. Recursion.
 *
 * The examples operate on Java UTF-16 char sequences. StringBuilder.reverse()
 * handles surrogate pairs; the two-pointer and stack examples are intended
 * for typical interview inputs containing basic Latin characters.
 */
public class ReverseEachWord {

    /*
     * Approach 1: StringBuilder
     *
     * Split using a literal space with a negative limit so empty tokens are
     * retained. Joining with the same delimiter preserves repeated spaces.
     *
     * Time: O(n)
     * Space: O(n)
     */
    public static String reverseUsingStringBuilder(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        String[] words = input.split(" ", -1);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            result.append(new StringBuilder(words[i]).reverse());

            if (i < words.length - 1) {
                result.append(' ');
            }
        }

        return result.toString();
    }

    /*
     * Approach 2: Two pointers
     *
     * Reverse each word's character array using left and right pointers.
     *
     * Time: O(n)
     * Space: O(n) for the split tokens and output.
     */
    public static String reverseUsingTwoPointers(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        String[] words = input.split(" ", -1);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            char[] characters = words[i].toCharArray();
            int left = 0;
            int right = characters.length - 1;

            while (left < right) {
                char temp = characters[left];
                characters[left] = characters[right];
                characters[right] = temp;
                left++;
                right--;
            }

            result.append(characters);

            if (i < words.length - 1) {
                result.append(' ');
            }
        }

        return result.toString();
    }

    /*
     * Approach 3: Java 8 Stream API
     *
     * Stream each word, reverse it with StringBuilder, and join the results.
     *
     * Time: O(n)
     * Space: O(n)
     */
    public static String reverseUsingStreams(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        return Arrays.stream(input.split(" ", -1))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
    }

    /*
     * Approach 4: Character array scan (without split)
     *
     * Find each contiguous non-whitespace range and reverse it in place.
     * All whitespace characters and their positions remain unchanged.
     *
     * Time: O(n)
     * Space: O(n) for the character array.
     */
    public static String reverseUsingCharacterArray(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        char[] characters = input.toCharArray();
        int index = 0;

        while (index < characters.length) {
            if (Character.isWhitespace(characters[index])) {
                index++;
                continue;
            }

            int start = index;

            while (index < characters.length
                    && !Character.isWhitespace(characters[index])) {
                index++;
            }

            reverseRange(characters, start, index - 1);
        }

        return new String(characters);
    }

    private static void reverseRange(char[] characters, int left, int right) {
        while (left < right) {
            char temp = characters[left];
            characters[left] = characters[right];
            characters[right] = temp;
            left++;
            right--;
        }
    }

    /*
     * Approach 5: Stack
     *
     * Push the characters of one word and pop them to produce the reverse.
     *
     * Time: O(n)
     * Space: O(n)
     */
    public static String reverseUsingStack(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        String[] words = input.split(" ", -1);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            Stack<Character> stack = new Stack<>();

            for (char character : words[i].toCharArray()) {
                stack.push(character);
            }

            while (!stack.isEmpty()) {
                result.append(stack.pop());
            }

            if (i < words.length - 1) {
                result.append(' ');
            }
        }

        return result.toString();
    }

    /*
     * Approach 6: Recursion
     *
     * Reverse a word recursively, then process each word independently.
     * This is useful for understanding recursion, but repeated substring and
     * concatenation operations make it less efficient for long inputs.
     *
     * Time: O(n^2) in the worst case due to recursive string copying.
     * Space: O(n) recursion depth, plus intermediate strings.
     */
    public static String reverseUsingRecursion(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        String[] words = input.split(" ", -1);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            result.append(reverseWordRecursively(words[i]));

            if (i < words.length - 1) {
                result.append(' ');
            }
        }

        return result.toString();
    }

    private static String reverseWordRecursively(String word) {
        if (word.length() <= 1) {
            return word;
        }

        return reverseWordRecursively(word.substring(1)) + word.charAt(0);
    }

    public static void main(String[] args) {
        String input = "Java Spring Boot";

        System.out.println("Input: " + input);
        System.out.println("Expected Output: avaJ gnirpS tooB");
        System.out.println();

        System.out.println("1. StringBuilder : "
                + reverseUsingStringBuilder(input));
        System.out.println("2. Two Pointers  : "
                + reverseUsingTwoPointers(input));
        System.out.println("3. Java Streams  : "
                + reverseUsingStreams(input));
        System.out.println("4. Character Array: "
                + reverseUsingCharacterArray(input));
        System.out.println("5. Stack         : "
                + reverseUsingStack(input));
        System.out.println("6. Recursion     : "
                + reverseUsingRecursion(input));

        // Additional test: repeated and leading/trailing spaces are preserved.
        String spacedInput = "  Java  Spring Boot  ";
        System.out.println();
        System.out.println("Input with extra spaces: [" + spacedInput + "]");
        System.out.println("Output: ["
                + reverseUsingStringBuilder(spacedInput) + "]");
    }
}

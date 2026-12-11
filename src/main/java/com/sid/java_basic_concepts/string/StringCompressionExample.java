package com.sid.java_basic_concepts.string;

/**
 * Run-length encodes consecutive repeated characters.
 */
public class StringCompressionExample {
    public static String compress(String value) {
        if (value == null || value.isEmpty()) return value;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < value.length(); ) {
            char current = value.charAt(i);
            int end = i;
            while (end < value.length() && value.charAt(end) == current) end++;
            result.append(current).append(end - i);
            i = end;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(compress("aaabbccccd"));
    }
}
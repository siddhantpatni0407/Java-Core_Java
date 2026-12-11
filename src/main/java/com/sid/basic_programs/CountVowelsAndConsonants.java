package com.sid.basic_programs;

/** Count English vowels and consonants, ignoring digits, spaces and punctuation. */
public class CountVowelsAndConsonants {
    public static int[] count(String input) {
        int vowels = 0;
        int consonants = 0;
        if (input != null) {
            for (char character : input.toLowerCase().toCharArray()) {
                if (character >= 'a' && character <= 'z') {
                    if ("aeiou".indexOf(character) >= 0) {
                        vowels++;
                    } else {
                        consonants++;
                    }
                }
            }
        }
        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {
        int[] result = count("Java 21 Programming!");
        System.out.println("Vowels: " + result[0] + ", consonants: " + result[1]);
    }
}

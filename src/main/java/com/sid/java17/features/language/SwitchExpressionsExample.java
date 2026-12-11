package com.sid.java17.features.language;

/**
 * Switch expressions became a permanent language feature in Java 14.
 */
public class SwitchExpressionsExample {
    static String getQuarter(int month) {
        return switch (month) {
            case 1, 2, 3 -> "Q1";
            case 4, 5, 6 -> "Q2";
            case 7, 8, 9 -> "Q3";
            case 10, 11, 12 -> "Q4";
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
    }

    public static void main(String[] args) {
        System.out.println(getQuarter(11));
    }
}

package com.sid.java_basic_concepts.string;

/**
 * Compares mutable StringBuilder and synchronized StringBuffer.
 */
public class StringBuilderVsStringBufferExample {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder("Java");
        builder.append(" 21").reverse();
        StringBuffer buffer = new StringBuffer("Java");
        buffer.append(" 21");
        System.out.println("StringBuilder: " + builder);
        System.out.println("StringBuffer: " + buffer);
    }
}
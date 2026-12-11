package com.sid.java_basic_concepts.string;

/**
 * Demonstrates string literals, heap objects and String.intern().
 */
public class StringPoolExample {
    public static void main(String[] args) {
        String literalOne = "Java";
        String literalTwo = "Java";
        String heapString = new String("Java");
        String pooled = heapString.intern();
        System.out.println("Literals share reference: " + (literalOne == literalTwo));
        System.out.println("Heap object differs: " + (literalOne == heapString));
        System.out.println("intern returns pooled reference: " + (literalOne == pooled));
    }
}
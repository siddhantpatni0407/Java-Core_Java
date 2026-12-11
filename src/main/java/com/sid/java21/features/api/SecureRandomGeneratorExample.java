package com.sid.java21.features.api;

import java.security.SecureRandom;

/**
 * Uses SecureRandom for security-sensitive random values; not RandomGenerator.of("SecureRandom").
 */
public class SecureRandomGeneratorExample {
    public static void main(String[] args) {
        SecureRandom secureRandom = new SecureRandom();
        System.out.println("Secure random int: " + secureRandom.nextInt(100));
        byte[] token = new byte[16];
        secureRandom.nextBytes(token);
        System.out.println("Generated " + token.length + " random bytes");
    }
}
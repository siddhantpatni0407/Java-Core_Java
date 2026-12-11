package com.sid.java17.features.api;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HexFormat;
import java.util.Optional;
import java.util.random.RandomGenerator;

/**
 * Demonstrates useful JDK APIs available by Java 17.
 */
public class JdkApiEnhancementsExample {
    public static void main(String[] args) throws Exception {
        System.out.println("Optional empty: " + Optional.empty().isEmpty());
        System.out.println("String blank: " + "   ".isBlank());
        System.out.println("String lines: " + "Java\n17".lines().toList());
        System.out.println("Repeat: " + "Hi ".repeat(3));

        byte[] bytes = {0x01, 0x2A, (byte) 0xFF};
        System.out.println("Hex: " + HexFormat.ofDelimiter(":").formatHex(bytes));
        System.out.println("Random: " + RandomGenerator.getDefault().nextInt(1, 101));

        Path file = Files.createTempFile("java17-", ".txt");
        try {
            Files.writeString(file, "Files.readString and writeString");
            System.out.println(Files.readString(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}

package com.sid.java_basic_concepts.string;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * A simple application-level string canonicalization map.
 * This is an educational simulation, not the JVM's String Pool.
 */
public class CustomStringPool {
    private static final ConcurrentMap<String, String> STRING_POOL = new ConcurrentHashMap<>();

    public static String intern(String value) {
        if (value == null) {
            throw new IllegalArgumentException("value cannot be null");
        }
        return STRING_POOL.computeIfAbsent(value, key -> key);
    }

    public static void main(String[] args) {
        String first = intern(new String("Hello"));
        String second = intern(new String("Hello"));
        String jvmPooled = "Hello";

        System.out.println("Custom pool returns canonical reference: " + (first == second));
        System.out.println("Custom pool and JVM pool are distinct: " + (first != jvmPooled));
        System.out.println("Content equality: " + first.equals(jvmPooled));
    }
}

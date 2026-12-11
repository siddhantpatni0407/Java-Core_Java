package com.sid.java21.features.api;

import java.util.random.RandomGenerator;

/**
 * RandomGenerator was introduced in Java 17; included as a related JDK API.
 */
public class RandomGeneratorExample {
    public static void main(String[] args) {
        RandomGenerator random = RandomGenerator.of("L128X256MixRandom");
        System.out.println("Random int: " + random.nextInt());
        System.out.println("Random double: " + random.nextDouble());
    }
}
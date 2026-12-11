package com.sid.java21.features.runtime;

import java.lang.management.ManagementFactory;

/**
 * Java 21: reports active garbage collectors; run with -XX:+UseZGC -XX:+ZGenerational to select Generational ZGC.
 */
public class GenerationalZgcExample {
    public static void main(String[] args) {
        System.out.println("Active garbage collectors:");
        ManagementFactory.getGarbageCollectorMXBeans()
                .forEach(bean -> System.out.println("- " + bean.getName()));
        System.out.println("For Generational ZGC, launch with -XX:+UseZGC -XX:+ZGenerational");
    }
}
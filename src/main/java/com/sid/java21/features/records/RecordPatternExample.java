package com.sid.java21.features.records;

/**
 * Java 21: record patterns deconstruct records in instanceof and switch.
 */
public class RecordPatternExample {
    record Person(String name, int age) {
    }

    static void print(Object value) {
        if (value instanceof Person(String name, int age)) {
            System.out.println("Name: " + name + ", age: " + age);
        }
    }

    public static void main(String[] args) {
        print(new Person("John", 30));
    }
}
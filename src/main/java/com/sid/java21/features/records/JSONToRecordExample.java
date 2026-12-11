package com.sid.java21.features.records;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Demonstrates mapping nested JSON into Java records (requires the repository's Jackson dependency).
 */
record Address(String city, String country) {
}

record Person(String name, int age, Address address) {
}

public class JSONToRecordExample {
    public static void main(String[] args) throws Exception {
        String json = """
                {"name":"Alice","age":30,"address":{"city":"New York","country":"USA"}}
                """;
        Person person = new ObjectMapper().readValue(json, Person.class);
        System.out.println("Name: " + person.name());
        System.out.println("City: " + person.address().city());
    }
}
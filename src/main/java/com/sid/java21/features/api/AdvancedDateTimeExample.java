package com.sid.java21.features.api;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Date/time API usage on Java 21 (the API itself predates Java 21).
 */
public class AdvancedDateTimeExample {
    public static void main(String[] args) {
        LocalDateTime value = LocalDateTime.parse("2024-12-15T14:30:00", DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        System.out.println("Parsed: " + value);
        System.out.println("New York: " + value.atZone(ZoneId.of("America/New_York")));
    }
}
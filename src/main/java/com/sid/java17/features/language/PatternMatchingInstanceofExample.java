package com.sid.java17.features.language;

/**
 * Java 16+: pattern matching for instanceof combines type check and cast.
 */
public class PatternMatchingInstanceofExample {
    record Circle(double radius) {
    }

    record Rectangle(double width, double height) {
    }

    static double area(Object shape) {
        if (shape instanceof Circle circle) return Math.PI * circle.radius() * circle.radius();
        if (shape instanceof Rectangle rectangle) return rectangle.width() * rectangle.height();
        throw new IllegalArgumentException("Unsupported shape");
    }

    public static void main(String[] args) {
        System.out.println(area(new Circle(3)));
        System.out.println(area(new Rectangle(4, 5)));
    }
}

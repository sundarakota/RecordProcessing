package org.example.recordprocessing.model;

/**
 * A simple record representing a person.
 * Records automatically generate:
 * - Constructor with all fields
 * - Getter methods for each field
 * - equals() and hashCode()
 * - toString()
 */
public record Person(String name, int age, String email) {
    
    // Compact constructor - validates data
    public Person {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
    }
}


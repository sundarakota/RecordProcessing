package org.example.recordprocessing.controller;

import org.example.recordprocessing.model.Person;
import org.example.recordprocessing.model.ProcessedRecord;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

/**
 * REST controller demonstrating Java records usage.
 */
@RestController
@RequestMapping("/api")
public class RecordExampleController {
    
    /**
     * Returns a person record as JSON.
     * Jackson serializes the record by its components (name, age, email);
     * toString() is not used for JSON serialization.
     */
    @GetMapping("/person")
    public Person getPerson() {
        return new Person("John Doe", 30, "john@example.com");
    }
    
    /**
     * Returns a list of people records.
     */
    @GetMapping("/people")
    public List<Person> getAllPeople() {
        return List.of(
                new Person("Alice Smith", 28, "alice@example.com"),
                new Person("Bob Johnson", 35, "bob@example.com"),
                new Person("Charlie Brown", 42, "charlie@example.com")
        );
    }
    
    /**
     * Returns a processed record as JSON.
     */
    @GetMapping("/processed-record")
    public ProcessedRecord getProcessedRecord() {
        return new ProcessedRecord(
                1L,
                "Sample data",
                "COMPLETED",
                LocalDateTime.now()
        );
    }
    
    /**
     * Demonstrates record accessors (Java 16+).
     * Records automatically provide accessor methods for each field.
     */
    @GetMapping("/person-info")
    public String getPersonInfo() {
        Person person = new Person("Eve Wilson", 27, "eve@example.com");
        
        // Using record accessor methods
        String info;
        if (person.age() < 30) {
            info = "Young person: " + person.name() + " (" + person.age() + " years old)";
        } else {
            info = "Experienced person: " + person.name() + " (" + person.age() + " years old)";
        }
        
        return info;
    }
}


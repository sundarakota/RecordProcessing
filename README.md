# RecordProcessing

Small Spring Boot REST API demonstrating Java `record` usage with Java 17.

## Java 17 compatibility fix

This project is configured for:
- Java 17 (`<java.version>17</java.version>`)
- Spring Boot 3.2.x (Java 17 compatible)

## Record examples in this project

- `src/main/java/org/example/recordprocessing/model/Person.java`
- `src/main/java/org/example/recordprocessing/model/ProcessedRecord.java`
- `src/main/java/org/example/recordprocessing/controller/RecordExampleController.java`

`Person` uses a compact constructor to validate input:

```java
public record Person(String name, int age, String email) {
    public Person {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
    }
}
```

## Run locally

From the project root:

```bash
./mvnw clean spring-boot:run
```

App starts at: `http://localhost:8080`

## Test from Postman

### 1) Import the ready collection
In Postman, click **Import** and select:

- `postman/RecordProcessing.postman_collection.json`

The collection includes all 4 GET endpoints and a `baseUrl` variable.

### 2) Create requests manually (optional)
Use method `GET` for each URL:

- `http://localhost:8080/api/person`
- `http://localhost:8080/api/people`
- `http://localhost:8080/api/processed-record`
- `http://localhost:8080/api/person-info`

### 3) Optional Postman environment
Create variable:
- `baseUrl = http://localhost:8080`

Then call:
- `{{baseUrl}}/api/person`
- `{{baseUrl}}/api/people`
- `{{baseUrl}}/api/processed-record`
- `{{baseUrl}}/api/person-info`

### 4) Expected behavior
- Status code: `200 OK`
- JSON response for `/person`, `/people`, `/processed-record`
- Plain text response for `/person-info`

## Quick test with curl

If you want to verify endpoints without Postman, run:

```bash
curl -s http://localhost:8080/api/person
curl -s http://localhost:8080/api/people
curl -s http://localhost:8080/api/processed-record
curl -s http://localhost:8080/api/person-info
```

Tip: add `| jq` to pretty-print JSON responses if you have `jq` installed.

## Verify tests

```bash
./mvnw test
```

## Extra guide

Detailed Postman walkthrough: `POSTMAN_GUIDE.md`


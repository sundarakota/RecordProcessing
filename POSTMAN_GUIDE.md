# Running RecordProcessing with Postman - Step-by-Step Guide

## Prerequisites
- Postman installed (download from https://www.postman.com/downloads/)
- Java 17 or later installed (project targets Java 17)
- Maven installed (or use the included `mvnw`)

## Step 1: Start the Spring Boot Application

Open a terminal and navigate to the project directory:

```bash
cd /Users/sundarakota/IdeaProjects/RecordProcessing
```

Run the application using Maven:

```bash
cd /Users/sundarakota/IdeaProjects/RecordProcessing
./mvnw spring-boot:run
```

Or if you prefer using your IDE, simply run the `RecordProcessingApplication.java` class.

You should see output like:
```
... (Spring Boot startup logs)
Tomcat started on port(s): 8080 (http)
```

The application is now running on `http://localhost:8080`

## Step 2: Open Postman

1. Launch Postman
2. Click **Import**
3. Select `postman/RecordProcessing.postman_collection.json`
4. Use the imported requests directly, or create requests manually

## Step 3: Test the API Endpoints

### Endpoint 1: Get a Single Person
- **Method:** GET
- **URL:** `http://localhost:8080/api/person`
- **Expected Response:**
```json
{
  "name": "John Doe",
  "age": 30,
  "email": "john@example.com"
}
```

### Endpoint 2: Get All People
- **Method:** GET
- **URL:** `http://localhost:8080/api/people`
- **Expected Response:**
```json
[
  {
    "name": "Alice Smith",
    "age": 28,
    "email": "alice@example.com"
  },
  {
    "name": "Bob Johnson",
    "age": 35,
    "email": "bob@example.com"
  },
  {
    "name": "Charlie Brown",
    "age": 42,
    "email": "charlie@example.com"
  }
]
```

### Endpoint 3: Get a Processed Record
- **Method:** GET
- **URL:** `http://localhost:8080/api/processed-record`
- **Expected Response:**
```json
{
  "id": 1,
  "data": "Sample data",
  "status": "COMPLETED",
  "processedAt": "2026-03-28T10:30:45.123456"
}
```

### Endpoint 4: Get Person Info using Record Accessors
- **Method:** GET
- **URL:** `http://localhost:8080/api/person-info`
- **Expected Response:**
```
"Young person: Eve Wilson (27 years old)"
```

## Optional: Quick curl validation

Before using Postman, you can confirm the app is reachable from terminal:

```bash
curl -s http://localhost:8080/api/person
```

## Step 4: In Postman

For each endpoint above:

1. **Create a new request:** Click "+" or "New"
2. **Select GET method** from the dropdown
3. **Paste the URL** in the request URL field
4. **Click Send** button
5. View the response in the Response panel below

## Tips for Testing

- **Check Status Code:** You should see `200 OK` for successful requests
- **Pretty Print JSON:** Postman automatically formats JSON responses. Click "Pretty" tab to see formatted JSON
- **Save Requests:** Click the Save button to save these requests to a collection for future use
- **Environment Variables:** You can create an environment with variable `{{baseUrl}}` = `http://localhost:8080` to reuse across requests

## Example: Using Environment Variables

1. In Postman, click the **gear icon** → Environments
2. Create a new environment called "Local"
3. Add a variable: `baseUrl` = `http://localhost:8080`
4. In each request, use: `{{baseUrl}}/api/person`

## Troubleshooting

- **Port 8080 already in use?** Change the port in `application.properties`:
  ```properties
  server.port=8081
  ```

- **Connection refused?** Make sure the Spring Boot app is running

- **CORS errors?** The API is set up for local testing; if testing from a different domain, CORS configuration may be needed

---

Enjoy testing your Java records implementation! 🚀


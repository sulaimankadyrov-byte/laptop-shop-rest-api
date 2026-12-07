# Assignment 9 — Laptop Shop REST API

Java 17+; Maven; Spring Boot 3.5.0. In-memory data, no database required.

1. Extract ZIP. Open the folder containing pom.xml in IntelliJ IDEA.
2. Select JDK 17 or 21; load Maven dependencies (internet required).
3. Run DemoApp.java or `mvn spring-boot:run` from the project folder.
4. Open http://localhost:8080/api/laptops in a browser.
5. Import Laptop Shop.postman_collection.json into Postman. Run all 12 requests in order after a fresh application start. Or use requests.http in IntelliJ with HTTP Client support.
6. Capture real screenshots: project tree, startup console, each of the 12 requests and responses. Add to your report.

Expected tests: 200, 200, 201, 200, 200, 200, 404, 400, 404, 404, 400, 400. After test 6 IDs should be 1, 2, 4, 5. Restart resets data. These are expected results, not verified HTTP execution results: Maven is unavailable in the preparation environment.

The provided report used Spring Boot 4.1.2; this project deliberately uses 3.5.0 with spring-boot-starter-web. Malformed JSON and nonnumeric IDs use Spring's default error body, not necessarily the custom error field.

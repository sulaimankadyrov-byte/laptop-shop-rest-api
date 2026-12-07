package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Main entry point of the application.
// @SpringBootApplication starts Spring Boot and scans the packages
// model, service and controller inside com.example.demo.
@SpringBootApplication
public class DemoApp {

    public static void main(String[] args) {
        // Starts the embedded web server (Tomcat) on port 8080
        SpringApplication.run(DemoApp.class, args);
    }
}

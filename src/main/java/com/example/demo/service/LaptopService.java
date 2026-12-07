package com.example.demo.service;

import com.example.demo.model.Laptop;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Business logic of the application.
// @Service tells Spring to create one object of this class and keep it.
// The data is stored in memory (a Map), the same idea as in SIW 1.
@Service
public class LaptopService {

    // Key is the laptop id, value is the laptop.
    // LinkedHashMap keeps the order in which laptops were added.
    private final Map<Integer, Laptop> laptops = new LinkedHashMap<>();

    // The id of the next new laptop
    private int nextId = 1;

    // Test data, created when the application starts
    public LaptopService() {
        create(new Laptop(0, "ROG Strix", "Gaming laptop", 1500, 5));
        create(new Laptop(0, "ThinkBook", "Office laptop", 800, 8));
        create(new Laptop(0, "MacBook Air", "Ultrabook", 1200, 6));
        create(new Laptop(0, "Legion 5", "Gaming laptop", 1300, 4));
    }

    // "synchronized" lets only one request change the data at a time,
    // because a web server handles many requests in parallel.

    // READ all laptops
    public synchronized List<Laptop> getAll() {
        return new ArrayList<>(laptops.values());
    }

    // READ one laptop, returns null if the id does not exist
    public synchronized Laptop getById(int id) {
        return laptops.get(id);
    }

    // CREATE a new laptop and give it a new id
    public synchronized Laptop create(Laptop laptop) {
        laptop.setId(nextId);
        nextId++;
        laptops.put(laptop.getId(), laptop);
        return laptop;
    }

    // UPDATE a laptop, returns null if the id does not exist
    public synchronized Laptop update(int id, Laptop newData) {
        Laptop existing = laptops.get(id);
        if (existing == null) {
            return null;
        }
        existing.setName(newData.getName());
        existing.setCategory(newData.getCategory());
        existing.setPrice(newData.getPrice());
        existing.setQuantity(newData.getQuantity());
        return existing;
    }

    // DELETE a laptop, returns false if the id does not exist
    public synchronized boolean delete(int id) {
        return laptops.remove(id) != null;
    }

    // Checks the data of a laptop.
    // Returns an error text, or null if everything is correct.
    public String validate(Laptop laptop) {
        if (laptop == null) {
            return "Laptop data is missing";
        }
        if (laptop.getName() == null || laptop.getName().trim().isEmpty()) {
            return "Name must not be empty";
        }
        if (laptop.getCategory() == null || laptop.getCategory().trim().isEmpty()) {
            return "Category must not be empty";
        }
        if (laptop.getPrice() < 0) {
            return "Price must not be negative";
        }
        if (laptop.getQuantity() < 0) {
            return "Quantity must not be negative";
        }
        return null;
    }
}

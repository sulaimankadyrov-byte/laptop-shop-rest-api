package com.example.demo.controller;

import com.example.demo.model.Laptop;
import com.example.demo.service.LaptopService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

// REST controller. It receives HTTP requests and returns JSON.
// All URLs of this class start with /api/laptops
@RestController
@RequestMapping("/api/laptops")
public class LaptopController {

    private final LaptopService service;

    // Spring gives the LaptopService object to the constructor (dependency injection)
    public LaptopController(LaptopService service) {
        this.service = service;
    }

    // GET /api/laptops - get all laptops (JSON array)
    @GetMapping
    public List<Laptop> getAll() {
        return service.getAll();
    }

    // GET /api/laptops/{id} - get one laptop by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int id) {
        Laptop laptop = service.getById(id);
        if (laptop == null) {
            return notFound(id);
        }
        return ResponseEntity.ok(laptop);
    }

    // POST /api/laptops - create a new laptop from the JSON body
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Laptop laptop) {
        String error = service.validate(laptop);
        if (error != null) {
            return ResponseEntity.badRequest().body(Map.of("error", error));
        }
        Laptop saved = service.create(laptop);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/laptops/{id} - update a laptop with the JSON body
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") int id, @RequestBody Laptop laptop) {
        String error = service.validate(laptop);
        if (error != null) {
            return ResponseEntity.badRequest().body(Map.of("error", error));
        }
        Laptop updated = service.update(id, laptop);
        if (updated == null) {
            return notFound(id);
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/laptops/{id} - delete a laptop by id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") int id) {
        boolean deleted = service.delete(id);
        if (!deleted) {
            return notFound(id);
        }
        return ResponseEntity.ok(Map.of("message", "Laptop " + id + " deleted"));
    }

    // Answer 404 Not Found with an error text
    private ResponseEntity<?> notFound(int id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Laptop not found: " + id));
    }
}

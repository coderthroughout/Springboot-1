package com.class3.springlesson.controllers;

import com.class3.springlesson.models.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final Map<Long, Product> productStore = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public ProductController() {
        long id1 = idCounter.getAndIncrement();
        productStore.put(id1, new Product(id1, "Tablet", 75000, "Electronics"));

        long id2 = idCounter.getAndIncrement();
        productStore.put(id2, new Product(id2, "Table", 8000, "Furniture"));
    }

    @GetMapping
    public List<Product> getAll() {
        return new ArrayList<>(productStore.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        Product product = productStore.get(id);
        if (product == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product input) {
        long id = idCounter.getAndIncrement();
        input.setId(id);
        productStore.put(id, input);
        return ResponseEntity.status(HttpStatus.CREATED).body(input);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product input) {
        Product existing = productStore.get(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setName(input.getName());
        existing.setPrice(input.getPrice());
        existing.setCategory(input.getCategory());
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Product removed = productStore.remove(id);
        if (removed == null) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public int countProducts() {
        return productStore.size();
    }
}

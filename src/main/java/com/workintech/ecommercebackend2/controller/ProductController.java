package com.workintech.ecommercebackend2.controller;

import com.workintech.ecommercebackend2.entity.Product;
import com.workintech.ecommercebackend2.exception.ResourceNotFoundException;
import com.workintech.ecommercebackend2.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @GetMapping("/products")
    public Map<String, Object> getProducts(
            @RequestParam(required = false) Long category,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String filter,
            @RequestParam(defaultValue = "25") int limit,
            @RequestParam(defaultValue = "0") int offset) {

        List<Product> all = productRepository.findAll();

        if (category != null) {
            all = all.stream()
                    .filter(p -> p.getCategory() != null &&
                            p.getCategory().getId().equals(category))
                    .collect(Collectors.toList());
        }

        if (filter != null && !filter.isEmpty()) {
            String f = filter.toLowerCase();
            all = all.stream()
                    .filter(p -> p.getName().toLowerCase().contains(f))
                    .collect(Collectors.toList());
        }

        if (sort != null && !sort.isEmpty()) {
            switch (sort) {
                case "price:asc" -> all.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
                case "price:desc" -> all.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));
                case "rating:asc" -> all.sort((a, b) -> Double.compare(a.getRating(), b.getRating()));
                case "rating:desc" -> all.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));
            }
        }

        int total = all.size();

        List<Product> paged = all.stream()
                .skip(offset)
                .limit(limit)
                .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        response.put("products", paged);
        response.put("total", total);
        return response;
    }

    @GetMapping("/products/{id}")
    public Product getById(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }
}

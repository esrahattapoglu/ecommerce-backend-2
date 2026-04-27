package com.workintech.ecommercebackend2.controller;

import com.workintech.ecommercebackend2.entity.Category;
import com.workintech.ecommercebackend2.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository categoryRepository;

    @GetMapping("/categories")
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }
}

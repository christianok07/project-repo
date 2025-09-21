package com.example.expensetracker;

import com.example.expensetracker.Category;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @GetMapping
    public Category[] getAllCategories() {
        return Category.values();
    }
}

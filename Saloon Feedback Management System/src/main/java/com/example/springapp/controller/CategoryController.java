package com.example.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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

import com.example.springapp.model.Category;
import com.example.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // Create Category
    @PostMapping
    public ResponseEntity<Category> createCategory(
            @RequestBody(required = false) Category category) {

        if (category == null ||
            category.getCategoryName() == null ||
            category.getCategoryName().isEmpty()) {

            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(
                categoryService.saveCategory(category),
                HttpStatus.CREATED
        );
    }

    // Get All Categories
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {

        List<Category> list = categoryService.getAllCategories();

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // Get Category By ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {

        Category category = categoryService.getCategoryById(id);

        return (category != null)
                ? new ResponseEntity<>(category, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Update Category
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable Long id,
            @RequestBody(required = false) Category category) {

        if (category == null ||
            category.getCategoryName() == null ||
            category.getCategoryName().isEmpty()) {

            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Category updated = categoryService.updateCategory(id, category);

        if (updated == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // Delete Category
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

        categoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Pagination
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Category>> getCategoriesPaginated(
            @PathVariable int page,
            @PathVariable int size) {

        return new ResponseEntity<>(
                categoryService.getCategoriesWithPagination(page, size),
                HttpStatus.OK
        );
    }
}

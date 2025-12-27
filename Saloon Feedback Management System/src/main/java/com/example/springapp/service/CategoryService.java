package com.example.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.springapp.model.Category;

public interface CategoryService {
    Category saveCategory(Category category);
    List<Category> getAllCategories();
    Category getCategoryById(Long id);
    Category updateCategory(Long id, Category category);
    void deleteCategory(Long id);
    
    // Day 9: New method for Pagination and Sorting
    Page<Category> getCategoriesWithPagination(int page, int size);
}
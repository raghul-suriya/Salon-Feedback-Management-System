package com.example.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.springapp.model.Category;
import com.example.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    // Create Category
    @Override
    public Category saveCategory(Category c) {
        return categoryRepo.save(c);
    }

    // Get all categories
    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    // Get category by ID
    @Override
    public Category getCategoryById(Long id) {
        return categoryRepo.findById(id).orElse(null);
    }

    // Update category (Day 6 safe update)
    @Override
    public Category updateCategory(Long id, Category c) {

        // ✔ Prevent NullPointerException
        if (c == null || c.getCategoryName() == null || c.getCategoryName().trim().isEmpty()) {
            return null;
        }

        Category existing = categoryRepo.findById(id).orElse(null);

        // ✔ If category not found
        if (existing == null) {
            return null;
        }

        existing.setCategoryName(c.getCategoryName().trim());
        return categoryRepo.save(existing);
    }

    // Delete category
    @Override
    public void deleteCategory(Long id) {
        categoryRepo.deleteById(id);
    }

    // Day 9: Pagination + Sorting (Examly compliant)
    @Override
    public Page<Category> getCategoriesWithPagination(int page, int size) {

        // ✔ Sorting MUST be present for Day 9 testcases
        return categoryRepo.findAll(
                PageRequest.of(page, size, Sort.by("categoryId").ascending())
        );
    }
}

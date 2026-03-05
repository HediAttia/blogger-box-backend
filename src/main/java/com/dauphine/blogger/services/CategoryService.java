package com.dauphine.blogger.services;

import com.dauphine.blogger.models.Category;
import com.dauphine.blogger.repositories.CategoryRepository;
import org.springframework.stereotype.Service;
import com.dauphine.blogger.exceptions.CategoryNotFoundException;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAll(String name) {
        if (name != null && !name.isBlank()) {
            return categoryRepository.findByNameContainingIgnoreCase(name);
        }
        return categoryRepository.findAll();
    }

    public Category getById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + id));
    }

    public Category create(String name) {
        Category c = new Category();
        c.setId(UUID.randomUUID());
        c.setName(name);
        return categoryRepository.save(c);
    }

    public Category update(UUID id, String name) {
        Category existing = getById(id);
        if (existing == null) return null;
        existing.setName(name);
        return categoryRepository.save(existing);
    }

    public Category patch(UUID id, String name) {
        Category existing = getById(id);
        if (existing == null) return null;
        if (name != null && !name.isBlank()) existing.setName(name);
        return categoryRepository.save(existing);
    }

    public void delete(UUID id) {
        categoryRepository.deleteById(id);
    }
}
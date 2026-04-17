package com.lamine.bloggerboxbackend.service;

import com.lamine.bloggerboxbackend.entity.Category;
import com.lamine.bloggerboxbackend.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {
    private final CategoryRepository repository;
    
    public CategoryService(CategoryRepository repository) { this.repository = repository; }
    public List<Category> getAll() { return repository.findAll(); }
    public Category getById(UUID id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
    }
    public Category create(String name) { return repository.save(new Category(name)); }
    public Category update(UUID id, String name) {
        Category category = getById(id);
        category.setName(name);
        return repository.save(category);
    }
    public UUID deleteById(UUID id) {
        repository.deleteById(id);
        return id;
    }
}

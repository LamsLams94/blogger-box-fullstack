package com.lamine.bloggerboxbackend.controller;

import com.lamine.bloggerboxbackend.entity.Category;
import com.lamine.bloggerboxbackend.service.CategoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/categories")
@CrossOrigin(origins = "*")
public class CategoryController {
    private final CategoryService service;
    
    public CategoryController(CategoryService service) { this.service = service; }
    
    @GetMapping
    public List<Category> retrieveAllCategories() { return service.getAll(); }
    
    @GetMapping("{id}")
    public Category retrieveCategoryById(@PathVariable UUID id) { return service.getById(id); }
    
    @PostMapping
    public Category createCategory(@RequestBody CategoryCreateRequest request) { 
        return service.create(request.name()); 
    }
    
    @PutMapping("{id}")
    public Category updateCategory(@PathVariable UUID id, @RequestBody CategoryCreateRequest request) { 
        return service.update(id, request.name()); 
    }
    
    @DeleteMapping("{id}")
    public UUID deleteCategory(@PathVariable UUID id) { return service.deleteById(id); }
    
    public record CategoryCreateRequest(String name) {}
}

package com.lamine.bloggerboxbackend.service;

import com.lamine.bloggerboxbackend.entity.Category;
import com.lamine.bloggerboxbackend.entity.Post;
import com.lamine.bloggerboxbackend.repository.CategoryRepository;
import com.lamine.bloggerboxbackend.repository.PostRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;

    public PostService(PostRepository postRepository, CategoryRepository categoryRepository) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Post> getAll() {
        return postRepository.findAll();
    }

    public Post create(String title, String content, UUID categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        Post post = new Post(title, content, category);
        return postRepository.save(post);
    }
}

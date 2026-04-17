package com.lamine.bloggerboxbackend.controller;

import com.lamine.bloggerboxbackend.entity.Post;
import com.lamine.bloggerboxbackend.service.PostService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/posts")
@CrossOrigin(origins = "*")
public class PostController {
    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping
    public List<Post> retrieveAllPosts() {
        return service.getAll();
    }

    @PostMapping
    public Post createPost(@RequestBody PostCreateRequest request) {
        return service.create(request.title(), request.content(), request.categoryId());
    }

    public record PostCreateRequest(String title, String content, UUID categoryId) {}
}

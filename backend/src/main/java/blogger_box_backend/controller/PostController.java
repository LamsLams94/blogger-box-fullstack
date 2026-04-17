package blogger_box_backend.controller;

import blogger_box_backend.entity.Post;
import blogger_box_backend.service.PostService;
import blogger_box_backend.requests.PostRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/v1/posts")
@CrossOrigin(origins = "http://localhost:4200")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAll() {
        return ResponseEntity.ok(postService.getAll());
    }

    @PostMapping
    public ResponseEntity<Post> create(@RequestBody PostRequest request) {
        return ResponseEntity.status(201).body(postService.create(
            request.getTitle(), 
            request.getContent(), 
            request.getCategoryId()
        ));
    }
}
package blogger_box_backend.controller;

import blogger_box_backend.entity.Category;
import blogger_box_backend.entity.Post;
import blogger_box_backend.service.CategoryService;
import blogger_box_backend.service.PostService;
import blogger_box_backend.requests.CategoryRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/categories")
@Tag(name = "Category API", description = "Gestion des catégories")
public class CategoryController {

    private final CategoryService categoryService;
    private final PostService postService;

    public CategoryController(CategoryService categoryService, PostService postService) {
        this.categoryService = categoryService;
        this.postService = postService;
    }

    @GetMapping
    @Operation(summary = "Lister toutes les catégories")
    public ResponseEntity<List<Category>> getAll() {
        return ResponseEntity.ok(categoryService.getAll());
    }

    @PostMapping
    @Operation(summary = "Créer une nouvelle catégorie")
    public ResponseEntity<Category> create(@RequestBody CategoryRequest request) {
        return ResponseEntity.status(201).body(categoryService.create(request.getName()));
    }

    @GetMapping("/{id}/posts")
    @Operation(summary = "Lister les articles d'une catégorie spécifique", description = "Endpoint de sous-ressource")
    public ResponseEntity<List<Post>> getPostsByCategory(@PathVariable UUID id) {
        return ResponseEntity.ok(postService.getAllByCategoryId(id));
    }
}
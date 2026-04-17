package blogger_box_backend.service;

import blogger_box_backend.entity.Category;
import blogger_box_backend.entity.Post;
import blogger_box_backend.repository.CategoryRepository;
import blogger_box_backend.repository.PostRepository;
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

    // VOICI LA MÉTHODE MANQUANTE QUI RÈGLE L'ERREUR DANS TON CONTROLLER !
    public List<Post> getAllByCategoryId(UUID categoryId) {
        return postRepository.findByCategoryId(categoryId);
    }
}
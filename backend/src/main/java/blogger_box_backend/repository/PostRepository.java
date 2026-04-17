package blogger_box_backend.repository;

import blogger_box_backend.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID> {
    
    // Cette ligne est obligatoire pour que le service puisse chercher par catégorie
    List<Post> findByCategoryId(UUID categoryId);
}
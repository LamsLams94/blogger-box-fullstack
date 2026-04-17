package blogger_box_backend.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

public class PostRequest {
    @Schema(description = "Titre de l'article", example = "Le match du siècle")
    private String title;
    @Schema(description = "Contenu de l'article", example = "Quel match incroyable...")
    private String content;
    @Schema(description = "ID de la catégorie associée")
    private UUID categoryId;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public UUID getCategoryId() { return categoryId; }
    public void setCategoryId(UUID categoryId) { this.categoryId = categoryId; }
}

package blogger_box_backend.requests;

import io.swagger.v3.oas.annotations.media.Schema;

public class CategoryRequest {
    @Schema(description = "Nom de la catégorie", example = "Football")
    private String name;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

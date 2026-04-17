package blogger_box_backend.exceptions;
import java.util.UUID;

public class CategoryNotFoundByIdException extends RuntimeException {
    public CategoryNotFoundByIdException(UUID id) {
        super("Category with ID " + id + " not found.");
    }
}

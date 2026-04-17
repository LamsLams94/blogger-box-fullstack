package blogger_box_backend;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Blogger Box Backend",
        description = "Endpoints et APIs de la plateforme Blogger Box",
        version = "1.0.0",
        contact = @Contact(name = "Lamine")
    )
)
public class BloggerBoxBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BloggerBoxBackendApplication.class, args);
    }
}

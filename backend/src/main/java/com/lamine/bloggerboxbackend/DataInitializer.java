package com.lamine.bloggerboxbackend;

import com.lamine.bloggerboxbackend.entity.Category;
import com.lamine.bloggerboxbackend.entity.Post;
import com.lamine.bloggerboxbackend.repository.CategoryRepository;
import com.lamine.bloggerboxbackend.repository.PostRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final PostRepository postRepository;

    public DataInitializer(CategoryRepository categoryRepository, PostRepository postRepository) {
        this.categoryRepository = categoryRepository;
        this.postRepository = postRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0) {
            System.out.println("🌱 Initialisation des données de test...");
            
            Category foot = categoryRepository.save(new Category("Football"));
            Category pol = categoryRepository.save(new Category("Politique"));
            Category jeux = categoryRepository.save(new Category("Jeux vidéo"));

            postRepository.save(new Post(
                "Le retour du grand derby", 
                "Un match exceptionnel hier soir avec des rebondissements incroyables jusqu'à la dernière minute. Les supporters étaient en feu !", 
                foot
            ));
            
            postRepository.save(new Post(
                "Élections : les nouveaux enjeux", 
                "Analyse des derniers sondages et des programmes des principaux candidats pour les prochaines échéances électorales nationales.", 
                pol
            ));
            
            postRepository.save(new Post(
                "Test de la nouvelle console Next-Gen", 
                "Graphismes époustouflants en 4K, temps de chargement inexistants : notre avis complet sur la machine qui va dominer le salon.", 
                jeux
            ));
            
            System.out.println("✅ Données de test (Catégories et Articles) générées !");
        }
    }
}

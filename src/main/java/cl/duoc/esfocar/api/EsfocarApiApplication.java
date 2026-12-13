package cl.duoc.esfocar.api;

import cl.duoc.esfocar.api.model.Categoria;
import cl.duoc.esfocar.api.repository.CategoriaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class EsfocarApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(EsfocarApiApplication.class, args);
    }

    @Bean
    CommandLineRunner initCategories(CategoriaRepository categoriaRepository) {
        return args -> {
            if (categoriaRepository.count() == 0) {
                List<String> defaults = List.of("Geografía", "Tecnología", "Matemáticas", "Historia", "Ciencias");
                for (String name : defaults) {
                    Categoria c = new Categoria();
                    c.setNombre(name);
                    categoriaRepository.save(c);
                }
            }
        };
    }
}

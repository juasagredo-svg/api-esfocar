package cl.duoc.esfocar.api.repository;

import cl.duoc.esfocar.api.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Optional<Quiz> findByTituloAndProfesorEmail(String titulo, String profesorEmail);

    List<Quiz> findByProfesorEmail(String profesorEmail);
}

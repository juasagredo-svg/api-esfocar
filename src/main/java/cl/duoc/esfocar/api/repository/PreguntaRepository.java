package cl.duoc.esfocar.api.repository;

import cl.duoc.esfocar.api.model.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {
    List<Pregunta> findByQuizId(Long quizId);
}

package cl.duoc.esfocar.api.repository;

import cl.duoc.esfocar.api.model.RespuestaAlumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RespuestaAlumnoRepository extends JpaRepository<RespuestaAlumno, Long> {
    List<RespuestaAlumno> findByAlumnoId(Long alumnoId);
    List<RespuestaAlumno> findByPreguntaId(Long preguntaId);
}

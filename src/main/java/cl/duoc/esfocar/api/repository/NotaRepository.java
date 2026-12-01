package cl.duoc.esfocar.api.repository;

import cl.duoc.esfocar.api.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    List<Nota> findByAlumnoEmail(String alumnoEmail);
}

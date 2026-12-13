package cl.duoc.esfocar.api.repository;

import cl.duoc.esfocar.api.model.Documento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {
    List<Documento> findByUsuarioEmail(String usuarioEmail);
}

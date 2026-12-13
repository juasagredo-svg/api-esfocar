package cl.duoc.esfocar.api.repository;

import cl.duoc.esfocar.api.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNombre(String nombre);
    Categoria findByNombre(String nombre);
}

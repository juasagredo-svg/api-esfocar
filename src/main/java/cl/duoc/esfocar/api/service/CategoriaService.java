package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.CategoriaDto;
import cl.duoc.esfocar.api.model.Categoria;
import cl.duoc.esfocar.api.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {
    @Autowired private CategoriaRepository categoriaRepository;

    public List<CategoriaDto> listarCategorias() {
        return categoriaRepository.findAll().stream()
                .map(c -> new CategoriaDto(c.getId(), c.getNombre()))
                .collect(Collectors.toList());
    }

    public CategoriaDto crearCategoria(CategoriaDto dto) {
        if (categoriaRepository.existsByNombre(dto.nombre())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La categoría ya existe");
        }
        Categoria c = new Categoria();
        c.setNombre(dto.nombre());
        Categoria guardada = categoriaRepository.save(c);
        return new CategoriaDto(guardada.getId(), guardada.getNombre());
    }

    public void eliminarCategoria(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada");
        }
        categoriaRepository.deleteById(id);
    }
}

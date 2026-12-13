package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.UsuarioDto;
import cl.duoc.esfocar.api.model.Usuario;
import cl.duoc.esfocar.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {
    @Autowired private UsuarioRepository repo;

    public UsuarioDto registrar(UsuarioDto dto) {
        String email = dto.email().trim().toLowerCase();
        if (repo.findByEmail(email).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo ya está registrado");
        }
        Usuario u = new Usuario();
        u.setEmail(email);
        u.setNombre(dto.nombre().trim());
        u.setRol(dto.rol());
        u.setCursoAsignado(dto.cursoAsignado());
        u.setCreatedBy(dto.createdBy());
        Usuario guardado = repo.save(u);
        return new UsuarioDto(
                guardado.getNombre(),
                guardado.getEmail(),
                guardado.getRol(),
                guardado.getCursoAsignado(),
                guardado.getCreatedBy()
        );
    }

    public List<UsuarioDto> listar(String rol) {
        List<Usuario> usuarios = (rol == null || rol.isBlank())
                ? repo.findAll()
                : repo.findByRol(rol.toUpperCase());
        return usuarios.stream().map(u -> new UsuarioDto(
                u.getNombre(),
                u.getEmail(),
                u.getRol(),
                u.getCursoAsignado(),
                u.getCreatedBy()
        )).collect(Collectors.toList());
    }

    public UsuarioDto obtener(Long id) {
        Usuario u = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return new UsuarioDto(
                u.getNombre(),
                u.getEmail(),
                u.getRol(),
                u.getCursoAsignado(),
                u.getCreatedBy()
        );
    }

    public UsuarioDto actualizar(Long id, UsuarioDto dto) {
        Usuario u = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        u.setEmail(dto.email().trim().toLowerCase());
        u.setNombre(dto.nombre().trim());
        u.setRol(dto.rol());
        u.setCursoAsignado(dto.cursoAsignado());
        u.setCreatedBy(dto.createdBy());
        Usuario guardado = repo.save(u);
        return new UsuarioDto(
                guardado.getNombre(),
                guardado.getEmail(),
                guardado.getRol(),
                guardado.getCursoAsignado(),
                guardado.getCreatedBy()
        );
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        repo.deleteById(id);
    }
}

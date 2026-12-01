package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.UsuarioDto;
import cl.duoc.esfocar.api.model.Usuario;
import cl.duoc.esfocar.api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public Usuario registrar(UsuarioDto dto) {
        String email = dto.email().trim().toLowerCase();
        Usuario usuario = repo.findByEmail(email).orElseGet(Usuario::new);
        usuario.setEmail(email);
        usuario.setNombre(dto.nombre().trim());
        usuario.setRol(dto.rol());
        usuario.setCreadoPorEmail(dto.creadoPorEmail());
        return repo.save(usuario);
    }

    public List<Usuario> listar(String rol) {
        if (rol == null || rol.isBlank()) {
            return repo.findAll();
        }
        return repo.findByRol(rol.toUpperCase());
    }
}

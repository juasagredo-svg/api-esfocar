package cl.duoc.esfocar.api.controller;

import cl.duoc.esfocar.api.dto.UsuarioDto;
import cl.duoc.esfocar.api.model.Usuario;
import cl.duoc.esfocar.api.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario crear(@Valid @RequestBody UsuarioDto dto) {
        return service.registrar(dto);
    }

    @GetMapping
    public List<Usuario> listar(@RequestParam(required = false) String rol) {
        return service.listar(rol);
    }
}

package cl.duoc.esfocar.api.controller;

import cl.duoc.esfocar.api.dto.DocumentoDto;
import cl.duoc.esfocar.api.model.Documento;
import cl.duoc.esfocar.api.service.DocumentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping({"/api/documentos", "/api/docs"})
@CrossOrigin(origins = "*")
public class DocumentoController {
    @Autowired private DocumentoService service;

    @GetMapping
    public List<Documento> listar(@RequestParam(required = false) String usuario) {
        return service.listarPorUsuario(usuario);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Documento registrar(@Valid @RequestBody DocumentoDto dto) {
        return service.registrar(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

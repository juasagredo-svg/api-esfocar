package cl.duoc.esfocar.api.controller;

import cl.duoc.esfocar.api.dto.NotaDto;
import cl.duoc.esfocar.api.model.Nota;
import cl.duoc.esfocar.api.service.NotaService;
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
import java.util.Map;

@RestController
@RequestMapping("/api/notas")
public class NotaController {
    private final NotaService service;

    public NotaController(NotaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Nota registrar(@Valid @RequestBody NotaDto dto) {
        return service.registrar(dto);
    }

    @GetMapping
    public List<Nota> listar(@RequestParam String alumno) {
        return service.listarPorAlumno(alumno);
    }

    @GetMapping("/promedio")
    public Map<String, Object> promedio(@RequestParam String alumno) {
        double promedio = service.promedio(alumno);
        return Map.of("alumno", alumno, "promedio", promedio, "aprobado", NotaService.aprobada(promedio));
    }
}

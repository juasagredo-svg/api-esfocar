package cl.duoc.esfocar.api.controller;

import cl.duoc.esfocar.api.dto.QuizDto;
import cl.duoc.esfocar.api.dto.CategoriaDto;
import cl.duoc.esfocar.api.dto.PreguntaDto;
import cl.duoc.esfocar.api.dto.RespuestaDto;
import cl.duoc.esfocar.api.dto.RespuestaEnviarDto;
import cl.duoc.esfocar.api.model.Quiz;
import cl.duoc.esfocar.api.model.Pregunta;
import cl.duoc.esfocar.api.service.QuizService;
import cl.duoc.esfocar.api.service.CategoriaService;
import cl.duoc.esfocar.api.service.NotaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "*")
public class QuizController {
    @Autowired private QuizService service;
    @Autowired private CategoriaService categoriaService;

    // ---------- CATEGORÍAS ----------
    @GetMapping("/categorias")
    public List<CategoriaDto> listarCategorias() {
        return categoriaService.listarCategorias();
    }

    @PostMapping("/categorias")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaDto crearCategoria(@Valid @RequestBody CategoriaDto dto) {
        return categoriaService.crearCategoria(dto);
    }

    @DeleteMapping("/categorias/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id) {
        categoriaService.eliminarCategoria(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- QUIZZES ----------
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Quiz crear(@Valid @RequestBody QuizDto dto) {
        return service.guardar(dto);
    }

    @GetMapping
    public List<Quiz> listar(@RequestParam(required = false) String profesor,
                             @RequestParam(required = false) String curso) {
        if (curso != null && !curso.isBlank()) {
            return service.listarPorCurso(curso);
        }
        return service.listar(profesor);
    }

    @GetMapping("/{id}")
    public Quiz obtener(@PathVariable Long id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/puntaje")
    public Map<String, Object> puntaje(@PathVariable Long id, @RequestBody List<Integer> respuestas) {
        Quiz quiz = service.buscar(id);
        int correctas = service.puntaje(quiz, respuestas);
        int total = quiz.getPreguntas().size();
        int porcentaje = total == 0 ? 0 : (int) Math.round(correctas * 100.0 / total);
        double nota = NotaService.calcularNota(porcentaje);
        return Map.of(
                "correctas", correctas,
                "total", total,
                "porcentaje", porcentaje,
                "nota", nota,
                "aprobada", NotaService.aprobada(nota)
        );
    }

    // ---------- PREGUNTAS ----------
    @PostMapping("/{quizId}/preguntas")
    public Pregunta agregarPregunta(@PathVariable Long quizId,
                                    @Valid @RequestBody PreguntaDto dto) {
        return service.agregarPregunta(quizId, dto);
    }

    @PostMapping({"/responder", "/api/quizzes/responder"})
    public RespuestaDto responder(@RequestBody RespuestaEnviarDto dto) {
        return service.responder(dto.alumnoId(), dto);
    }

    @DeleteMapping("/preguntas/{id}")
    public ResponseEntity<Void> eliminarPregunta(@PathVariable Long id) {
        service.eliminarPregunta(id);
        return ResponseEntity.noContent().build();
    }
}

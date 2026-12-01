package cl.duoc.esfocar.api.controller;

import cl.duoc.esfocar.api.dto.QuizDto;
import cl.duoc.esfocar.api.model.Quiz;
import cl.duoc.esfocar.api.service.NotaService;
import cl.duoc.esfocar.api.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {
    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Quiz crear(@Valid @RequestBody QuizDto dto) {
        return service.guardar(dto);
    }

    @GetMapping
    public List<Quiz> listar(@RequestParam(required = false) String profesor) {
        return service.listar(profesor);
    }

    @GetMapping("/{id}")
    public Quiz obtener(@PathVariable Long id) {
        return service.buscar(id);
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
}

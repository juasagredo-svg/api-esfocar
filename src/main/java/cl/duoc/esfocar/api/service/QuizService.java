package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.PreguntaDto;
import cl.duoc.esfocar.api.dto.QuizDto;
import cl.duoc.esfocar.api.model.Pregunta;
import cl.duoc.esfocar.api.model.Quiz;
import cl.duoc.esfocar.api.repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {
    private final QuizRepository repo;

    public QuizService(QuizRepository repo) {
        this.repo = repo;
    }

    public Quiz guardar(QuizDto dto) {
        String profesor = dto.profesorEmail().trim().toLowerCase();
        Quiz quiz = repo.findByTituloAndProfesorEmail(dto.titulo().trim(), profesor).orElseGet(Quiz::new);
        quiz.setTitulo(dto.titulo().trim());
        quiz.setProfesorEmail(profesor);
        quiz.getPreguntas().clear();
        for (PreguntaDto p : dto.preguntas()) {
            Pregunta pregunta = new Pregunta();
            pregunta.setTexto(p.texto());
            pregunta.setOpciones(new ArrayList<>(p.opciones()));
            pregunta.setCorrecta(p.correcta());
            pregunta.setRetroalimentacion(p.retroalimentacion());
            quiz.getPreguntas().add(pregunta);
        }
        return repo.save(quiz);
    }

    public List<Quiz> listar(String profesorEmail) {
        if (profesorEmail == null || profesorEmail.isBlank()) {
            return repo.findAll();
        }
        return repo.findByProfesorEmail(profesorEmail.trim().toLowerCase());
    }

    public Quiz buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trivia no encontrada"));
    }

    public int puntaje(Quiz quiz, List<Integer> respuestas) {
        int correctas = 0;
        for (int i = 0; i < quiz.getPreguntas().size() && i < respuestas.size(); i++) {
            Integer respuesta = respuestas.get(i);
            if (respuesta != null && respuesta == quiz.getPreguntas().get(i).getCorrecta()) {
                correctas++;
            }
        }
        return correctas;
    }
}

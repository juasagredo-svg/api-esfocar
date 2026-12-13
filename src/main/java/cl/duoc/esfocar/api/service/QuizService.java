package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.PreguntaDto;
import cl.duoc.esfocar.api.dto.QuizDto;
import cl.duoc.esfocar.api.dto.RespuestaDto;
import cl.duoc.esfocar.api.dto.RespuestaEnviarDto;
import cl.duoc.esfocar.api.model.Categoria;
import cl.duoc.esfocar.api.model.Pregunta;
import cl.duoc.esfocar.api.model.Quiz;
import cl.duoc.esfocar.api.model.RespuestaAlumno;
import cl.duoc.esfocar.api.repository.CategoriaRepository;
import cl.duoc.esfocar.api.repository.PreguntaRepository;
import cl.duoc.esfocar.api.repository.QuizRepository;
import cl.duoc.esfocar.api.repository.RespuestaAlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {
    @Autowired private QuizRepository repo;
    @Autowired private CategoriaRepository categoriaRepository;
    @Autowired private PreguntaRepository preguntaRepository;
    @Autowired private RespuestaAlumnoRepository respuestaAlumnoRepository;

    public Quiz guardar(QuizDto dto) {
        Categoria cat = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada"));
        Quiz quiz = repo.findByTituloAndProfesorEmail(dto.titulo().trim(), dto.profesorEmail().trim().toLowerCase())
                .orElseGet(Quiz::new);
        quiz.setTitulo(dto.titulo().trim());
        quiz.setProfesorEmail(dto.profesorEmail().trim().toLowerCase());
        quiz.setCurso(dto.curso().trim().toUpperCase());
        quiz.setCategoria(cat);
        quiz.getPreguntas().clear();
        for (PreguntaDto p : dto.preguntas()) {
            Pregunta pregunta = new Pregunta();
            pregunta.setQuiz(quiz);
            pregunta.setTexto(p.texto());
            pregunta.setOpciones(new java.util.ArrayList<>(p.opciones()));
            pregunta.setCorrecta(p.correcta());
            pregunta.setFeedbackCorrecto(p.feedbackCorrecto());
            pregunta.setFeedbackIncorrecto(p.feedbackIncorrecto());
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

    public List<Quiz> listarPorCurso(String curso) {
        String cursoNormalizado = curso.trim().toUpperCase();
        return repo.findAll().stream()
                .filter(quiz -> cursoNormalizado.equals(quiz.getCurso()))
                .collect(Collectors.toList());
    }

    public Quiz buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz no encontrado"));
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz no encontrado");
        }
        repo.deleteById(id);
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

    public Pregunta agregarPregunta(Long quizId, PreguntaDto dto) {
        Quiz q = repo.findById(quizId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz no encontrado"));
        Pregunta p = new Pregunta();
        p.setQuiz(q);
        p.setTexto(dto.texto());
        p.setOpciones(new java.util.ArrayList<>(dto.opciones()));
        p.setCorrecta(dto.correcta());
        p.setFeedbackCorrecto(dto.feedbackCorrecto());
        p.setFeedbackIncorrecto(dto.feedbackIncorrecto());
        return preguntaRepository.save(p);
    }

    public void eliminarPregunta(Long id) {
        if (!preguntaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pregunta no encontrada");
        }
        preguntaRepository.deleteById(id);
    }

    public RespuestaDto responder(Long alumnoId, RespuestaEnviarDto dto) {
        Pregunta p = preguntaRepository.findById(dto.preguntaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pregunta no encontrada"));

        // El alumno envía el índice como string ("0", "1", "2", "3")
        int indiceRespuesta;
        try {
            indiceRespuesta = Integer.parseInt(dto.respuesta().trim());
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La respuesta debe ser un número (0-3)");
        }

        boolean correcta = indiceRespuesta == p.getCorrecta();

        RespuestaAlumno ra = new RespuestaAlumno();
        ra.setPreguntaId(p.getId());
        ra.setAlumnoId(alumnoId);
        ra.setRespuestaEnviada(dto.respuesta());
        ra.setCorrecta(correcta);
        respuestaAlumnoRepository.save(ra);

        return new RespuestaDto(
                correcta,
                correcta ? p.getFeedbackCorrecto() : p.getFeedbackIncorrecto()
        );
    }

    public List<RespuestaAlumno> respuestasPorAlumno(Long alumnoId) {
        return respuestaAlumnoRepository.findByAlumnoId(alumnoId);
    }
}

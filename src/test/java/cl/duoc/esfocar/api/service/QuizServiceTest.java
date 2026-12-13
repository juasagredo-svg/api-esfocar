package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.PreguntaDto;
import cl.duoc.esfocar.api.dto.QuizDto;
import cl.duoc.esfocar.api.model.Categoria;
import cl.duoc.esfocar.api.model.Pregunta;
import cl.duoc.esfocar.api.model.Quiz;
import cl.duoc.esfocar.api.repository.CategoriaRepository;
import cl.duoc.esfocar.api.repository.QuizRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class QuizServiceTest {
    @Mock
    QuizRepository repo;

    @Mock
    CategoriaRepository categoriaRepository;

    @InjectMocks
    QuizService service;

    private Quiz quizConCorrectas(int... correctas) {
        Quiz quiz = new Quiz();
        for (int c : correctas) {
            Pregunta p = new Pregunta();
            p.setCorrecta(c);
            quiz.getPreguntas().add(p);
        }
        return quiz;
    }

    @Test
    void guardar_reemplazaLasPreguntasDeUnaTriviaExistente() {
        Quiz existente = quizConCorrectas(0, 1, 2);
        when(repo.findByTituloAndProfesorEmail("Trivia 1", "profe@esfocar.cl")).thenReturn(Optional.of(existente));
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(new Categoria()));
        when(repo.save(any(Quiz.class))).thenAnswer(i -> i.getArgument(0));
        PreguntaDto p = new PreguntaDto(
            "¿Capital de Chile?",
            List.of("Lima", "Santiago", "Quito", "Bogotá"),
            1,
            null,
            null
        );

        Quiz guardado = service.guardar(new QuizDto(" Trivia 1 ", "PROFE@esfocar.cl", "1a", 1L, List.of(p)));

        assertEquals(1, guardado.getPreguntas().size());
        assertEquals("¿Capital de Chile?", guardado.getPreguntas().get(0).getTexto());
        assertEquals(4, guardado.getPreguntas().get(0).getOpciones().size());
    }

    @Test
    void listar_filtraPorProfesorSoloSiSeIndica() {
        when(repo.findByProfesorEmail("profe@esfocar.cl")).thenReturn(List.of(new Quiz()));
        when(repo.findAll()).thenReturn(List.of(new Quiz(), new Quiz()));

        assertEquals(1, service.listar(" PROFE@esfocar.cl ").size());
        assertEquals(2, service.listar("").size());
    }

    @Test
    void buscar_devuelveLaTriviaOLanzaNotFound() {
        Quiz quiz = new Quiz();
        when(repo.findById(1L)).thenReturn(Optional.of(quiz));
        when(repo.findById(99L)).thenReturn(Optional.empty());

        assertEquals(quiz, service.buscar(1L));
        assertThrows(ResponseStatusException.class, () -> service.buscar(99L));
    }

    @Test
    void puntaje_cuentaSoloLasRespuestasCorrectas() {
        Quiz quiz = quizConCorrectas(0, 1, 2, 3);

        assertEquals(4, service.puntaje(quiz, List.of(0, 1, 2, 3)));
        assertEquals(2, service.puntaje(quiz, List.of(0, 0, 2, 0)));
        assertEquals(1, service.puntaje(quiz, Arrays.asList(0, null)));
        assertEquals(0, service.puntaje(quiz, List.of()));
    }
}

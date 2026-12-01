package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.NotaDto;
import cl.duoc.esfocar.api.model.Nota;
import cl.duoc.esfocar.api.repository.NotaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NotaServiceTest {
    @Mock
    NotaRepository repo;

    @InjectMocks
    NotaService service;

    private Nota notaConValor(double valor) {
        Nota n = new Nota();
        n.setNota(valor);
        return n;
    }

    @Test
    void registrar_recalculaLaNotaEnElServidor() {
        when(repo.save(any(Nota.class))).thenAnswer(i -> i.getArgument(0));

        Nota n = service.registrar(new NotaDto(" ALUMNO@esfocar.cl ", "Trivia 1", 80, 7.0, 1000L));

        assertEquals("alumno@esfocar.cl", n.getAlumnoEmail());
        assertEquals(5.5, n.getNota(), 0.001);
        assertEquals(80, n.getPorcentaje());
    }

    @Test
    void listarPorAlumno_buscaConElCorreoNormalizado() {
        when(repo.findByAlumnoEmail("ana@esfocar.cl")).thenReturn(List.of(notaConValor(5.0)));

        assertEquals(1, service.listarPorAlumno(" ANA@esfocar.cl ").size());
    }

    @Test
    void promedio_calculaElPromedioConUnDecimal() {
        when(repo.findByAlumnoEmail("ana@esfocar.cl")).thenReturn(List.of(notaConValor(4.0), notaConValor(5.0), notaConValor(6.0)));
        when(repo.findByAlumnoEmail("sin@esfocar.cl")).thenReturn(List.of());

        assertEquals(5.0, service.promedio("ana@esfocar.cl"), 0.001);
        assertEquals(0.0, service.promedio("sin@esfocar.cl"), 0.001);
    }

    @Test
    void calcularNota_usaEscalaDeUnoASieteConSesentaPorCientoDeExigencia() {
        assertEquals(1.0, NotaService.calcularNota(0), 0.001);
        assertEquals(4.0, NotaService.calcularNota(60), 0.001);
        assertEquals(7.0, NotaService.calcularNota(100), 0.001);
        assertEquals(7.0, NotaService.calcularNota(150), 0.001);
    }

    @Test
    void aprobada_desdeCuatro() {
        assertTrue(NotaService.aprobada(4.0));
        assertFalse(NotaService.aprobada(3.9));
    }
}

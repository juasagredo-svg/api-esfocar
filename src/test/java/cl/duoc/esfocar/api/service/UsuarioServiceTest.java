package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.UsuarioDto;
import cl.duoc.esfocar.api.model.Usuario;
import cl.duoc.esfocar.api.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {
    @Mock
    UsuarioRepository repo;

    @InjectMocks
    UsuarioService service;

    @Test
    void registrar_normalizaElCorreoYGuardaElUsuario() {
        when(repo.findByEmail("ana@esfocar.cl")).thenReturn(Optional.empty());
        when(repo.save(any(Usuario.class))).thenAnswer(i -> i.getArgument(0));

        UsuarioDto u = service.registrar(new UsuarioDto(" Ana ", " ANA@esfocar.cl ", "ALUMNO", "1A", "profe@esfocar.cl"));

        assertEquals("ana@esfocar.cl", u.email());
        assertEquals("Ana", u.nombre());
        assertEquals("ALUMNO", u.rol());
        assertEquals("profe@esfocar.cl", u.createdBy());
        verify(repo).save(any(Usuario.class));
    }

    @Test
    void listar_filtraPorRolSoloSiSeIndica() {
        Usuario alumno = new Usuario();
        alumno.setRol("ALUMNO");
        when(repo.findByRol("ALUMNO")).thenReturn(List.of(alumno));
        when(repo.findAll()).thenReturn(List.of(alumno, new Usuario()));

        assertEquals(1, service.listar("alumno").size());
        assertEquals(2, service.listar(null).size());
    }
}

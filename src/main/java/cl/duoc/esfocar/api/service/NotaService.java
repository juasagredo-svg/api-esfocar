package cl.duoc.esfocar.api.service;

import cl.duoc.esfocar.api.dto.NotaDto;
import cl.duoc.esfocar.api.model.Nota;
import cl.duoc.esfocar.api.repository.NotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService {
    private final NotaRepository repo;

    public NotaService(NotaRepository repo) {
        this.repo = repo;
    }

    public Nota registrar(NotaDto dto) {
        Nota nota = new Nota();
        nota.setAlumnoEmail(dto.alumnoEmail().trim().toLowerCase());
        nota.setQuizTitulo(dto.quizTitulo().trim());
        nota.setPorcentaje(dto.porcentaje());
        nota.setNota(calcularNota(dto.porcentaje()));
        nota.setFecha(dto.fecha());
        return repo.save(nota);
    }

    public List<Nota> listarPorAlumno(String alumnoEmail) {
        return repo.findByAlumnoEmail(alumnoEmail.trim().toLowerCase());
    }

    public double promedio(String alumnoEmail) {
        List<Nota> notas = listarPorAlumno(alumnoEmail);
        if (notas.isEmpty()) {
            return 0.0;
        }
        double suma = 0.0;
        for (Nota n : notas) {
            suma += n.getNota();
        }
        return Math.round((suma / notas.size()) * 10) / 10.0;
    }

    public static double calcularNota(int porcentaje) {
        int p = Math.max(0, Math.min(100, porcentaje));
        double nota = p >= 60 ? 4.0 + 3.0 * (p - 60) / 40.0 : 1.0 + 3.0 * p / 60.0;
        return Math.round(nota * 10) / 10.0;
    }

    public static boolean aprobada(double nota) {
        return nota >= 4.0;
    }
}

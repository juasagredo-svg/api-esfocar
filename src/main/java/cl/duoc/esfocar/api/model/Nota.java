package cl.duoc.esfocar.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Nota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String alumnoEmail;
    private String quizTitulo;
    private int porcentaje;
    private double nota;
    private long fecha;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAlumnoEmail() { return alumnoEmail; }
    public void setAlumnoEmail(String alumnoEmail) { this.alumnoEmail = alumnoEmail; }
    public String getQuizTitulo() { return quizTitulo; }
    public void setQuizTitulo(String quizTitulo) { this.quizTitulo = quizTitulo; }
    public int getPorcentaje() { return porcentaje; }
    public void setPorcentaje(int porcentaje) { this.porcentaje = porcentaje; }
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
    public long getFecha() { return fecha; }
    public void setFecha(long fecha) { this.fecha = fecha; }
}

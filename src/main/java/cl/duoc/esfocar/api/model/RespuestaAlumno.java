package cl.duoc.esfocar.api.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "respuestas_alumno")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaAlumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long preguntaId;

    @Column(nullable = false)
    private Long alumnoId;

    @Column(nullable = false)
    private String respuestaEnviada;

    @Column(nullable = false)
    private Boolean correcta;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @PrePersist
    protected void onCreate() {
        this.fechaRegistro = LocalDateTime.now();
    }
}

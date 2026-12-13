package cl.duoc.esfocar.api.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "preguntas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pregunta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String texto;

    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn(name = "orden")
    private List<String> opciones = new java.util.ArrayList<>();

    @Column(nullable = false)
    private int correcta; // índice de la opción correcta (0-3)

    @Column(columnDefinition = "TEXT")
    private String feedbackCorrecto; // mensaje del profesor si acierta

    @Column(columnDefinition = "TEXT")
    private String feedbackIncorrecto; // mensaje del profesor si falla
}

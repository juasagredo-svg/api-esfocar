package cl.duoc.esfocar.api.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String nombre;

    @Column(nullable = false)
    private String rol; // ADMIN, PROFESOR, ALUMNO

    @Column(name = "curso_asignado")
    private String cursoAsignado; // Ej: "1A", "1B", null para admin

    @Column(name = "created_by")
    private String createdBy; // email del admin que lo creó
}

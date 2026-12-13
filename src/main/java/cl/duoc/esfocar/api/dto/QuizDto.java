package cl.duoc.esfocar.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record QuizDto(
        @NotBlank String titulo,
        @NotBlank String profesorEmail,
        @NotBlank String curso, // "1A", "1B"
        @NotNull Long categoriaId,
        @NotNull @Valid List<PreguntaDto> preguntas
) {
}

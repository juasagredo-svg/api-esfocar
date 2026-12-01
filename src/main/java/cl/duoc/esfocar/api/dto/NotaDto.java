package cl.duoc.esfocar.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record NotaDto(
        @NotBlank String alumnoEmail,
        @NotBlank String quizTitulo,
        @Min(0) @Max(100) int porcentaje,
        double nota,
        long fecha
) {
}

package cl.duoc.esfocar.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PreguntaDto(
        @NotBlank String texto,
        @NotNull @Size(min = 4, max = 4) List<String> opciones,
        @Min(0) @Max(3) int correcta,
        String feedbackCorrecto,
        String feedbackIncorrecto
) {
}

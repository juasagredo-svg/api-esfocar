package cl.duoc.esfocar.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RespuestaEnviarDto(
        @NotNull Long preguntaId,
        @NotNull Long alumnoId,
        @NotBlank String respuesta
) {
}

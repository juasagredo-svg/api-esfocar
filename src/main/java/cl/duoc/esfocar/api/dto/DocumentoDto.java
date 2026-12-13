package cl.duoc.esfocar.api.dto;

import jakarta.validation.constraints.NotBlank;

public record DocumentoDto(
        @NotBlank String usuarioEmail,
        @NotBlank String titulo,
        @NotBlank String nombreArchivo,
        @NotBlank String mimeType,
        long sizeBytes,
        long fecha
) {
}

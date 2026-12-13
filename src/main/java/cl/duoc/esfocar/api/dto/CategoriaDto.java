package cl.duoc.esfocar.api.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaDto(
        Long id,
        @NotBlank String nombre
) {
}

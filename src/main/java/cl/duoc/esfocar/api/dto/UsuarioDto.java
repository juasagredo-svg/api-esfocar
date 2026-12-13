package cl.duoc.esfocar.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UsuarioDto(
        @NotBlank String nombre,
        @NotBlank @Email String email,
        @NotBlank @Pattern(regexp = "ADMIN|PROFESOR|ALUMNO") String rol,
        String cursoAsignado,
        String createdBy
) {
}

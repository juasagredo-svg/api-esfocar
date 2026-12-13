package cl.duoc.esfocar.api.dto;

public record RespuestaDto(
        Boolean correcta,
        String feedback
) {
}

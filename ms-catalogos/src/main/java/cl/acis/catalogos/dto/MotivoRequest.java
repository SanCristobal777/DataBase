package cl.acis.catalogos.dto;

import cl.acis.catalogos.model.TipoMotivo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MotivoRequest(
        @NotNull TipoMotivo tipo,
        @NotBlank String texto) {}

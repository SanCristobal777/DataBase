package cl.acis.catalogos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipoRequest(
        @NotNull Long clienteId,
        @NotBlank String tipo,
        @NotBlank String marca,
        @NotBlank String modelo,
        @NotBlank String serie,
        @NotBlank String ubicacion,
        boolean exterior) {}

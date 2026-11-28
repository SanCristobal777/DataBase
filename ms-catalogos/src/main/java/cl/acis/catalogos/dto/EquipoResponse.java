package cl.acis.catalogos.dto;

public record EquipoResponse(
        Long id,
        Long clienteId,
        String tipo,
        String marca,
        String modelo,
        String serie,
        String ubicacion,
        boolean exterior,
        boolean activo) {}

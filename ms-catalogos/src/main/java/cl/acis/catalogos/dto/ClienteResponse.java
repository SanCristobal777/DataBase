package cl.acis.catalogos.dto;

public record ClienteResponse(
        Long id,
        String razonSocial,
        String rut,
        String contacto,
        String correo,
        String telefono,
        String direccion,
        Integer slaHoras,
        boolean activo) {}

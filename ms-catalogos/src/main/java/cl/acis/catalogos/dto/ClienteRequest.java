package cl.acis.catalogos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ClienteRequest(
        @NotBlank String razonSocial,
        @NotBlank String rut,
        String contacto,
        @Email String correo,
        String telefono,
        String direccion,
        Integer slaHoras) {}

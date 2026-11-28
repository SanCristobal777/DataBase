package cl.acis.ordenes.dto;

import cl.acis.ordenes.model.AccionOrden;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record AccionRequest(
        @NotNull AccionOrden accion,
        String motivo,
        LocalDateTime fecha,
        Long tecnicoId,
        Double lat,
        Double lon,
        String diagnostico,
        String actividades,
        String materiales,
        Integer cantidadFotosEvidencia) {}

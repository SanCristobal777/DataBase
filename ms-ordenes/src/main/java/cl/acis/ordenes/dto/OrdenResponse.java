package cl.acis.ordenes.dto;

import cl.acis.ordenes.model.EstadoOrden;
import cl.acis.ordenes.model.Prioridad;
import java.time.LocalDateTime;

public record OrdenResponse(
        Long id,
        String codigo,
        Long clienteId,
        Long equipoId,
        String tipoServicio,
        Prioridad prioridad,
        EstadoOrden estado,
        Long tecnicoId,
        Long creadoPorId,
        LocalDateTime fechaProgramada,
        String descripcion,
        String comentarioCliente,
        int slaHoras,
        LocalDateTime checkInEn,
        LocalDateTime checkOutEn,
        String diagnostico,
        String actividades,
        String materiales,
        LocalDateTime creadoEn,
        LocalDateTime modificadoEn) {}

package cl.acis.ordenes.repository;

import cl.acis.ordenes.model.EventoOrden;
import cl.acis.ordenes.model.OrdenTrabajo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoOrdenRepository extends JpaRepository<EventoOrden, Long> {
    List<EventoOrden> findByOrdenOrderByFechaAsc(OrdenTrabajo orden);

    void deleteByOrden(OrdenTrabajo orden);
}

package cl.acis.catalogos.repository;

import cl.acis.catalogos.model.Equipo;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    List<Equipo> findByClienteId(Long id);
}

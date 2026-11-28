package cl.acis.catalogos.repository;

import cl.acis.catalogos.model.*;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotivoRepository extends JpaRepository<MotivoCatalogo, Long> {
    List<MotivoCatalogo> findByTipo(TipoMotivo tipo);
}

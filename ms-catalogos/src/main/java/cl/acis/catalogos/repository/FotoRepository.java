package cl.acis.catalogos.repository;

import cl.acis.catalogos.model.FotoEvidencia;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FotoRepository extends JpaRepository<FotoEvidencia, Long> {
    List<FotoEvidencia> findByOrdenId(Long id);
}

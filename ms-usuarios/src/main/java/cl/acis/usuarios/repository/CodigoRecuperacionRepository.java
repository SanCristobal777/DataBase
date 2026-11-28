package cl.acis.usuarios.repository;

import cl.acis.usuarios.model.*;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodigoRecuperacionRepository extends JpaRepository<CodigoRecuperacion, Long> {
    Optional<CodigoRecuperacion> findTopByUsuarioAndCodigoAndUsadoFalseOrderByIdDesc(
            Usuario usuario, String codigo);
}

package cl.acis.catalogos.config;

import cl.acis.catalogos.model.*;
import cl.acis.catalogos.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;

@Configuration
public class DatosDemoConfig {
    @Bean
    CommandLineRunner demo(ClienteRepository c, EquipoRepository e, MotivoRepository m) {
        return x -> {
            if (c.count() == 0) {
                Cliente a = new Cliente();
                a.setRazonSocial("Clima Sur SpA");
                a.setRut("76.543.210-3");
                a.setCorreo("contacto@climasur.cl");
                a.setDireccion("Av. Providencia 123");
                c.save(a);
                Cliente b = new Cliente();
                b.setRazonSocial("Edificios ACIS Ltda.");
                b.setRut("96.687.200-7");
                b.setCorreo("mantencion@edificiosacis.cl");
                b.setDireccion("Alameda 456");
                c.save(b);
            }
            if (m.count() == 0) {
                MotivoCatalogo a = new MotivoCatalogo();
                a.setTipo(TipoMotivo.RECHAZO);
                a.setTexto("No puedo atender en la fecha asignada");
                m.save(a);
                MotivoCatalogo b = new MotivoCatalogo();
                b.setTipo(TipoMotivo.OBSERVACION);
                b.setTexto("La reparación requiere revisión adicional");
                m.save(b);
            }
        };
    }
}

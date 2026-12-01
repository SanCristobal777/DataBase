package cl.acis.catalogos.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import cl.acis.catalogos.config.ActorHeaders;
import cl.acis.catalogos.dto.*;
import cl.acis.catalogos.exception.*;
import cl.acis.catalogos.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest({CatalogoController.class, FotoController.class})
class CatalogoControllerTest {
    @Autowired MockMvc mvc;
    @MockBean CatalogoService catalogos;
    @MockBean FotoService fotos;
    @MockBean ActorHeaders headers;

    @Test
    void crearClienteValidoResponde200() throws Exception {
        when(headers.leer(any())).thenReturn(new ActorHeaders.Actor(1L, "ADMINISTRADOR"));
        when(catalogos.crearCliente(any()))
                .thenReturn(
                        new ClienteResponse(
                                1L, "Clima", "76.543.210-3", null, "a@a.cl", null, null, null, true));
        mvc.perform(
                        post("/api/clientes")
                                .header("X-Usuario-Id", "1")
                                .header("X-Usuario-Rol", "ADMINISTRADOR")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        "{\"razonSocial\":\"Clima\",\"rut\":\"76.543.210-3\",\"correo\":\"a@a.cl\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void clientesSinHeaderResponde401() throws Exception {
        when(headers.leer(any()))
                .thenThrow(new cl.acis.catalogos.exception.NoAutorizadoException("Faltan headers"));
        mvc.perform(get("/api/clientes")).andExpect(status().isUnauthorized());
    }

    @Test
    void clienteConCorreoInvalidoResponde400() throws Exception {
        when(headers.leer(any())).thenReturn(new ActorHeaders.Actor(1L, "ADMINISTRADOR"));
        mvc.perform(
                        post("/api/clientes")
                                .header("X-Usuario-Id", "1")
                                .header("X-Usuario-Rol", "ADMINISTRADOR")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        "{\"razonSocial\":\"Clima\",\"rut\":\"76.543.210-3\",\"correo\":\"correo-invalido\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void activarClienteComoAdministradorResponde200Activo() throws Exception {
        when(headers.leer(any())).thenReturn(new ActorHeaders.Actor(1L, "ADMINISTRADOR"));
        when(catalogos.activarCliente(1L))
                .thenReturn(new ClienteResponse(1L, "Clima", "76.543.210-3", null, null, null, null, null, true));

        mvc.perform(patch("/api/clientes/1/activar").header("X-Usuario-Id", "1").header("X-Usuario-Rol", "ADMINISTRADOR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activo").value(true));
    }

    @Test
    void activarEquipoComoJefaturaResponde200Activo() throws Exception {
        when(headers.leer(any())).thenReturn(new ActorHeaders.Actor(1L, "JEFATURA"));
        when(catalogos.activarEquipo(1L))
                .thenReturn(new EquipoResponse(1L, 1L, "Split", "Daikin", "X", "S1", "Oficina", false, true));

        mvc.perform(patch("/api/equipos/1/activar").header("X-Usuario-Id", "1").header("X-Usuario-Rol", "JEFATURA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activo").value(true));
    }

    @Test
    void activarComoTecnicoResponde403() throws Exception {
        when(headers.leer(any())).thenReturn(new ActorHeaders.Actor(1L, "TECNICO"));
        doThrow(new ProhibidoException("El rol no está autorizado"))
                .when(headers).exigir(any(), eq("ADMINISTRADOR"), eq("JEFATURA"));

        mvc.perform(patch("/api/clientes/1/activar").header("X-Usuario-Id", "1").header("X-Usuario-Rol", "TECNICO"))
                .andExpect(status().isForbidden());
    }

    @Test
    void activarConIdInexistenteResponde404() throws Exception {
        when(headers.leer(any())).thenReturn(new ActorHeaders.Actor(1L, "ADMINISTRADOR"));
        when(catalogos.activarCliente(999L))
                .thenThrow(new RecursoNoEncontradoException("Cliente no encontrado"));

        mvc.perform(patch("/api/clientes/999/activar").header("X-Usuario-Id", "1").header("X-Usuario-Rol", "ADMINISTRADOR"))
                .andExpect(status().isNotFound());
    }

    @Test
    void activarSinHeadersResponde401() throws Exception {
        when(headers.leer(any()))
                .thenThrow(new NoAutorizadoException("Faltan headers X-Usuario-Id y X-Usuario-Rol"));

        mvc.perform(patch("/api/clientes/1/activar")).andExpect(status().isUnauthorized());
    }
}

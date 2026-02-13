package com.diego.service;

import com.diego.exception.CitaNoEncontradaException;
import com.diego.exception.CitaYaCanceladaException;
import com.diego.model.Cita;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CitaServiceTest {

    private CitaService citaService;

    @BeforeEach
    void setUp() {
        citaService = new CitaService();
    }

    @Test
    void deberiaRegistrarCitaCorrectamente() {
        Cita cita = citaService.registrarCita(
                1,
                "Juan Perez",
                "12345678",
                LocalDateTime.now());

        assertNotNull(cita);
        assertEquals("Juan Perez", cita.getNombre());
        assertTrue(cita.isActivo());
    }

    @Test
    void deberiaBuscarCitaExistente() {
        citaService.registrarCita(1, "Juan", "12345678", LocalDateTime.now());

        Cita cita = citaService.buscarCita(1);

        assertEquals(1, cita.getId());
    }

    @Test
    void deberiaLanzarExcepcionSiCitaNoExiste() {
        assertThrows(CitaNoEncontradaException.class, () -> citaService.buscarCita(99));
    }

    @Test
    void deberiaCancelarCitaCorrectamente() {
        citaService.registrarCita(1, "Juan", "12345678", LocalDateTime.now());

        citaService.cancelarCita(1);

        Cita cita = citaService.buscarCita(1);
        assertFalse(cita.isActivo());
    }

    @Test
    void deberiaLanzarExcepcionSiYaEstaCancelada() {
        citaService.registrarCita(1, "Juan", "12345678", LocalDateTime.now());

        citaService.cancelarCita(1);

        assertThrows(CitaYaCanceladaException.class, () -> citaService.cancelarCita(1));
    }
}

package com.diego;

import com.diego.model.Cita;
import com.diego.service.CitaService;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        CitaService citaService = new CitaService();

        try {

            // Registrar citas (sin guardar en variables para evitar warnings)
            citaService.registrarCita(
                    1,
                    "Maria Lopez",
                    "87654321",
                    LocalDateTime.now());

            citaService.registrarCita(
                    2,
                    "Carlos Ruiz",
                    "11223344",
                    LocalDateTime.now());

            System.out.println("Citas registradas correctamente:");

            for (Cita cita : citaService.obtenerTodas()) {
                System.out.println("ID: " + cita.getId()
                        + " | Nombre: " + cita.getNombre()
                        + " | Telefono: " + cita.getTelefono()
                        + " | Activa: " + cita.isActivo());
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
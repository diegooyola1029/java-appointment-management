package com.diego.service;

import com.diego.exception.CitaNoEncontradaException;
import com.diego.exception.CitaYaCanceladaException;
import com.diego.model.Cita;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaService {

    private List<Cita> citas = new ArrayList<>();

    public Cita registrarCita(int id, String nombre, String telefono, LocalDateTime fecha) {

        ValidacionService.validarNombrePaciente(nombre);
        ValidacionService.validarTelefonoPaciente(telefono);

        Cita nuevaCita = new Cita(id, nombre, telefono, fecha);
        citas.add(nuevaCita);

        return nuevaCita;
    }

    public List<Cita> obtenerTodas() {
        return citas;
    }

    public Cita buscarCita(int id) {
        return citas.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new CitaNoEncontradaException("No se encontró la cita con id: " + id));
    }

    public void cancelarCita(int id) {
        Cita cita = buscarCita(id);

        if (!cita.isActivo()) {
            throw new CitaYaCanceladaException("La cita ya está cancelada");
        }

        cita.setActivo(false);
    }
}

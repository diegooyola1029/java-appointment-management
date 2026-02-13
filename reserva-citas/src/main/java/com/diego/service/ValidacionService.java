package com.diego.service;

import com.diego.exception.DatosInvalidosException;

public class ValidacionService {

    public static void validarNombrePaciente(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new DatosInvalidosException("El nombre no puede ser nulo o estar vacio");
        }
    }

    public static void validarTelefonoPaciente(String telefono) {
        if (telefono == null || telefono.isEmpty()) {
            throw new DatosInvalidosException("El telefono no puede ser nulo o estar vacio");
        }

        String soloDigitos = telefono.replaceAll("\\s", "");
        boolean siTieneSoloDigitos = soloDigitos.matches("\\d+");

        if (!siTieneSoloDigitos) {
            throw new DatosInvalidosException("El telefono debe contener solo digitos");
        }

        if (soloDigitos.length() < 8) {
            throw new DatosInvalidosException("El telefono debe tener al menos 8 digitos");
        }
    }
}
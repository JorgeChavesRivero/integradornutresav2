package com.sazon.mercadeo.validations;

import com.sazon.mercadeo.repositories.ICampañaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Component
public class CampañaValidacion {

    @Autowired
    private ICampañaRepositorio repositorio;

    public void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre es obligatorio: no puede estar vacío.");
        }
        int largo = nombre.trim().length();
        if (largo < 3 || largo > 80) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre debe tener entre 3 y 80 caracteres (tiene " + largo + ").");
        }
    }

    public void validarFechaFin(LocalDate fechaFin) {
        if (fechaFin == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de fin es obligatoria: no puede ser nula.");
        }
    }

    public void validarFechaFin(LocalDate fechaInicio, LocalDate fechaFin) {
        validarFechaFin(fechaFin);
        if (fechaInicio == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de inicio es obligatoria para validar la fecha de fin.");
        }
        if (!fechaFin.isAfter(fechaInicio)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de fin (" + fechaFin + ") debe ser posterior a la fecha de inicio ("
                            + fechaInicio + ").");
        }
    }

    public void validarNombreNoRepetido(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre es obligatorio para revisar si está repetido.");
        }
        if (repositorio.existsByNombreIgnoreCase(nombre.trim())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre '" + nombre.trim() + "' ya existe: no puede haber dos campañas con el mismo nombre.");
        }
    }
    
}
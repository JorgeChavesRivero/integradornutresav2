package com.sazon.mercadeo.services;

import com.sazon.mercadeo.models.Campaña;
import com.sazon.mercadeo.repositories.ICampañaRepositorio;
import com.sazon.mercadeo.validations.CampañaValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class CampañaServicio {

    @Autowired
    private ICampañaRepositorio repositorio;

    @Autowired
    private CampañaValidacion validador;

    public Campaña guardar(Campaña datos) {
        validador.validarNombre(datos.getNombre());
        validador.validarFechaFin(datos.getFechaInicio(), datos.getFechaFin());
        validador.validarNombreNoRepetido(datos.getNombre());
        return repositorio.save(datos);
    }

    public Campaña buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe una campaña con id " + id));
    }

    public List<Campaña> buscarTodos() {
        return repositorio.findAll();
    }

    public Campaña modificar(UUID id, Campaña datos) {
        Campaña existente = buscarPorId(id);

        validador.validarNombre(datos.getNombre());
        validador.validarFechaFin(datos.getFechaInicio(), datos.getFechaFin());
        // Solo revisa repetido si el nombre cambió; si no, chocaría consigo misma
        if (!existente.getNombre().equalsIgnoreCase(datos.getNombre().trim())) {
            validador.validarNombreNoRepetido(datos.getNombre());
        }

        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setFechaFin(datos.getFechaFin());
        existente.setActiva(datos.getActiva());

        return repositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No existe una campaña con id " + id);
        }
        repositorio.deleteById(id);
        return true;
    }

    public List<Campaña> buscarPorActivaTrue() {
        return repositorio.findByActivaTrue();
    }

    public List<Campaña> buscarPorFechaFinGreaterThanEqual(LocalDate fecha) {
        return repositorio.findByFechaFinGreaterThanEqual(fecha);
    }

    public List<Campaña> buscarPorNombreContainingIgnoreCase(String nombre) {
        return repositorio.findByNombreContainingIgnoreCase(nombre);
    }

}
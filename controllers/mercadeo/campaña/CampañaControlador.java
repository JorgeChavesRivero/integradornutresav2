package com.sazon.mercadeo.controllers.campaña;

import com.sazon.mercadeo.models.Campaña;
import com.sazon.mercadeo.services.CampañaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/campanias")
public class CampañaControlador {

    @Autowired
    private CampañaServicio servicio;

    @PostMapping
    public ResponseEntity<Campaña> crear(@RequestBody Campaña datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(datos));
    }

    @GetMapping
    public ResponseEntity<List<Campaña>> listar() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Campaña> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Campaña> modificar(@PathVariable UUID id, @RequestBody Campaña datos) {
        return ResponseEntity.ok(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/activa")
    public ResponseEntity<List<Campaña>> buscarActivas() {
        return ResponseEntity.ok(servicio.buscarPorActivaTrue());
    }

    @GetMapping("/buscar/fecha-fin")
    public ResponseEntity<List<Campaña>> buscarVigentes(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(servicio.buscarPorFechaFinGreaterThanEqual(fecha));
    }

    @GetMapping("/buscar/nombre")
    public ResponseEntity<List<Campaña>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(servicio.buscarPorNombreContainingIgnoreCase(nombre));
    }

}
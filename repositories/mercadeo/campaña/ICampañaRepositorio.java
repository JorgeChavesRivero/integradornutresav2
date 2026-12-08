package com.sazon.mercadeo.repositories.campaña;

import com.sazon.mercadeo.models.Campaña;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface ICampañaRepositorio extends JpaRepository<Campaña, UUID> {

    List<Campaña> findByActivaTrue();

    List<Campaña> findByFechaFinGreaterThanEqual(LocalDate fecha);

    List<Campaña> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCase(String nombre);

}
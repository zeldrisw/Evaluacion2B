package com.itsqmet.evaluacion_2.repository;

import com.itsqmet.evaluacion_2.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {

    // Consulta 1
    List<Evento> findByTipoOrderByNombreAsc(String tipo);

    // Consulta 3
    List<Evento> findByCapacidadGreaterThanEqualAndPonenteId(Integer capacidad, Long id);

    // Consulta 5
    List<Evento> findByPonenteIdOrderByFechaDesc(Long id);

}
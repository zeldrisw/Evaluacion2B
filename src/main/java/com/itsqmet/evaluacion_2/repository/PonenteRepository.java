package com.itsqmet.evaluacion_2.repository;

import com.itsqmet.evaluacion_2.model.Ponente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PonenteRepository extends JpaRepository<Ponente, Long> {

    // Consulta 2
    List<Ponente> findByEspecialidadContainingIgnoreCase(String especialidad);

}
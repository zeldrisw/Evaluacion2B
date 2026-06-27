package com.itsqmet.evaluacion_2.repository;

import com.itsqmet.evaluacion_2.model.Patrocinador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatrocinadorRepository extends JpaRepository<Patrocinador, Long> {

    // Consulta 4
    List<Patrocinador> findByMontoAporteBetweenOrderByMontoAporteDesc(Double minimo, Double maximo);

}
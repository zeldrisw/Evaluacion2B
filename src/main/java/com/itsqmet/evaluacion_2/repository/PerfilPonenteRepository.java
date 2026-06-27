package com.itsqmet.evaluacion_2.repository;

import com.itsqmet.evaluacion_2.model.PerfilPonente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilPonenteRepository extends JpaRepository<PerfilPonente, Long> {

}
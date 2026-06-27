package com.itsqmet.evaluacion_2.service;

import com.itsqmet.evaluacion_2.model.Patrocinador;
import com.itsqmet.evaluacion_2.repository.PatrocinadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatrocinadorService {

    @Autowired
    private PatrocinadorRepository repository;

    public List<Patrocinador> listar() {
        return repository.findAll();
    }

    public Patrocinador guardar(Patrocinador patrocinador) {
        return repository.save(patrocinador);
    }

    public Patrocinador buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Patrocinador actualizar(Patrocinador patrocinador) {
        return repository.save(patrocinador);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
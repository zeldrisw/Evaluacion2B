package com.itsqmet.evaluacion_2.service;

import com.itsqmet.evaluacion_2.model.Ponente;
import com.itsqmet.evaluacion_2.repository.PonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PonenteService {

    @Autowired
    private PonenteRepository repository;

    public List<Ponente> listar() {
        return repository.findAll();
    }

    public Ponente guardar(Ponente ponente) {
        return repository.save(ponente);
    }

    public Ponente buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Ponente actualizar(Ponente ponente) {
        return repository.save(ponente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
package com.itsqmet.evaluacion_2.service;

import com.itsqmet.evaluacion_2.model.PerfilPonente;
import com.itsqmet.evaluacion_2.repository.PerfilPonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilPonenteService {

    @Autowired
    private PerfilPonenteRepository repository;

    public List<PerfilPonente> listar() {
        return repository.findAll();
    }

    public PerfilPonente guardar(PerfilPonente perfil) {
        return repository.save(perfil);
    }

    public PerfilPonente buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public PerfilPonente actualizar(PerfilPonente perfil) {
        return repository.save(perfil);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
package com.itsqmet.evaluacion_2.service;

import com.itsqmet.evaluacion_2.model.Evento;
import com.itsqmet.evaluacion_2.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository repository;

    public List<Evento> listar() {
        return repository.findAll();
    }

    public Evento guardar(Evento evento) {
        return repository.save(evento);
    }

    public Evento buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Evento actualizar(Evento evento) {
        return repository.save(evento);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
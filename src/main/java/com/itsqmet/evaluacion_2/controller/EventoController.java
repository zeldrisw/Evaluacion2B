package com.itsqmet.evaluacion_2.controller;

import com.itsqmet.evaluacion_2.model.Evento;
import com.itsqmet.evaluacion_2.repository.EventoRepository;
import com.itsqmet.evaluacion_2.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
@CrossOrigin(origins = "*")
public class EventoController {

    @Autowired
    private EventoService service;

    @Autowired
    private EventoRepository repository;

    @GetMapping
    public List<Evento> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Evento buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Evento guardar(@Valid @RequestBody Evento evento) {
        return service.guardar(evento);
    }

    @PutMapping("/{id}")
    public Evento actualizar(@PathVariable Long id, @Valid @RequestBody Evento evento) {
        evento.setId(id);
        return service.actualizar(evento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/tipo/{tipo}")
    public List<Evento> buscarTipo(@PathVariable String tipo) {
        return repository.findByTipoOrderByNombreAsc(tipo);
    }

    @GetMapping("/capacidad/{capacidad}/ponente/{id}")
    public List<Evento> buscarCapacidad(@PathVariable Integer capacidad,
                                        @PathVariable Long id) {
        return repository.findByCapacidadGreaterThanEqualAndPonenteId(capacidad, id);
    }

    @GetMapping("/ponente/{id}")
    public List<Evento> eventosPonente(@PathVariable Long id) {
        return repository.findByPonenteIdOrderByFechaDesc(id);
    }
}
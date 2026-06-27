package com.itsqmet.evaluacion_2.controller;

import com.itsqmet.evaluacion_2.model.Ponente;
import com.itsqmet.evaluacion_2.service.PonenteService;
import com.itsqmet.evaluacion_2.repository.PonenteRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/ponentes")
public class PonenteController {

    @Autowired
    private PonenteService service;

    @Autowired
    private PonenteRepository repository;

    @GetMapping
    public List<Ponente> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Ponente buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Ponente guardar(@Valid @RequestBody Ponente ponente) {
        return service.guardar(ponente);
    }

    @PutMapping("/{id}")
    public Ponente actualizar(@PathVariable Long id, @Valid @RequestBody Ponente ponente) {
        ponente.setId(id);
        return service.actualizar(ponente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/especialidad/{especialidad}")
    public List<Ponente> buscarEspecialidad(@PathVariable String especialidad) {
        return repository.findByEspecialidadContainingIgnoreCase(especialidad);
    }
}
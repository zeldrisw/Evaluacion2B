package com.itsqmet.evaluacion_2.controller;

import com.itsqmet.evaluacion_2.model.Patrocinador;
import com.itsqmet.evaluacion_2.repository.PatrocinadorRepository;
import com.itsqmet.evaluacion_2.service.PatrocinadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patrocinadores")
public class PatrocinadorController {

    @Autowired
    private PatrocinadorService service;

    @Autowired
    private PatrocinadorRepository repository;

    @GetMapping
    public List<Patrocinador> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Patrocinador buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Patrocinador guardar(@Valid @RequestBody Patrocinador patrocinador) {
        return service.guardar(patrocinador);
    }

    @PutMapping("/{id}")
    public Patrocinador actualizar(@PathVariable Long id,
                                   @Valid @RequestBody Patrocinador patrocinador) {
        patrocinador.setId(id);
        return service.actualizar(patrocinador);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }


    @GetMapping("/aporte")
    public List<Patrocinador> buscarAporte(@RequestParam Double min,
                                           @RequestParam Double max) {
        return repository.findByMontoAporteBetweenOrderByMontoAporteDesc(min, max);
    }
}
package com.itsqmet.evaluacion_2.controller;

import com.itsqmet.evaluacion_2.model.PerfilPonente;
import com.itsqmet.evaluacion_2.service.PerfilPonenteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perfiles")
public class PerfilPonenteController {

    @Autowired
    private PerfilPonenteService service;

    @GetMapping
    public List<PerfilPonente> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public PerfilPonente buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public PerfilPonente guardar(@Valid @RequestBody PerfilPonente perfil) {
        return service.guardar(perfil);
    }

    @PutMapping("/{id}")
    public PerfilPonente actualizar(@PathVariable Long id, @Valid @RequestBody PerfilPonente perfil) {
        perfil.setId(id);
        return service.actualizar(perfil);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
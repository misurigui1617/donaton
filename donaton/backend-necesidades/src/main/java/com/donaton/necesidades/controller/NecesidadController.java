package com.donaton.necesidades.controller;

import com.donaton.necesidades.modelo.Necesidad;
import com.donaton.necesidades.repository.NecesidadRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/necesidades")
@CrossOrigin("*")
public class NecesidadController {

    private final NecesidadRepository repository;

    public NecesidadController(NecesidadRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Necesidad> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Necesidad crear(@RequestBody Necesidad necesidad) {
        return repository.save(necesidad);
    }
}

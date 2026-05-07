package com.donaton.donaciones.controller;

import com.donaton.donaciones.model.Donacion;
import com.donaton.donaciones.repository.DonacionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donaciones")
@CrossOrigin("*")
public class DonacionController {

    private final DonacionRepository repository;

    public DonacionController(DonacionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Donacion> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Donacion crear(@RequestBody Donacion d) {
        return repository.save(d);
    }
}
package com.tuempresa.puntos.controller;

import com.tuempresa.puntos.dto.PuntoPrestamoDTO;
import com.tuempresa.puntos.service.PuntoPrestamoService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/puntos")
public class PuntoPrestamoController {

    private final PuntoPrestamoService service;

    public PuntoPrestamoController(PuntoPrestamoService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<PuntoPrestamoDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<PuntoPrestamoDTO> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Mono<PuntoPrestamoDTO> create(@RequestBody PuntoPrestamoDTO dto) {
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public Mono<PuntoPrestamoDTO> update(@PathVariable Long id, @RequestBody PuntoPrestamoDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}


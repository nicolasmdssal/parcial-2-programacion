package com.tuempresa.bicicletas.controller;

import com.tuempresa.bicicletas.dto.BicicletaDTO;
import com.tuempresa.bicicletas.service.BicicletaService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/bicicletas")
public class BicicletaController {

    private final BicicletaService service;

    public BicicletaController(BicicletaService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<BicicletaDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<BicicletaDTO> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Mono<BicicletaDTO> create(@RequestBody BicicletaDTO dto) {
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public Mono<BicicletaDTO> update(@PathVariable Long id, @RequestBody BicicletaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}


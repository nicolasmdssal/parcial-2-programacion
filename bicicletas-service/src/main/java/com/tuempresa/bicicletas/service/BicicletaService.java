package com.tuempresa.bicicletas.service;

import com.tuempresa.bicicletas.dto.BicicletaDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BicicletaService {
    Flux<BicicletaDTO> findAll();
    Mono<BicicletaDTO> findById(Long id);
    Mono<BicicletaDTO> save(BicicletaDTO bicicletaDTO);
    Mono<BicicletaDTO> update(Long id, BicicletaDTO bicicletaDTO);
    Mono<Void> delete(Long id);
}


package com.tuempresa.puntos.service;

import com.tuempresa.puntos.dto.PuntoPrestamoDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PuntoPrestamoService {
    Flux<PuntoPrestamoDTO> findAll();
    Mono<PuntoPrestamoDTO> findById(Long id);
    Mono<PuntoPrestamoDTO> save(PuntoPrestamoDTO dto);
    Mono<PuntoPrestamoDTO> update(Long id, PuntoPrestamoDTO dto);
    Mono<Void> delete(Long id);
}


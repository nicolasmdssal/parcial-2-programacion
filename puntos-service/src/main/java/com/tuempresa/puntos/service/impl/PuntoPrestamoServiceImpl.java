package com.tuempresa.puntos.service.impl;

import com.tuempresa.puntos.dto.PuntoPrestamoDTO;
import com.tuempresa.puntos.mapper.PuntoPrestamoMapper;
import com.tuempresa.puntos.model.PuntoPrestamo;
import com.tuempresa.puntos.repository.PuntoPrestamoRepository;
import com.tuempresa.puntos.service.PuntoPrestamoService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PuntoPrestamoServiceImpl implements PuntoPrestamoService {

    private final PuntoPrestamoRepository repository;
    private final PuntoPrestamoMapper mapper;

    public PuntoPrestamoServiceImpl(PuntoPrestamoRepository repository, PuntoPrestamoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Flux<PuntoPrestamoDTO> findAll() {
        return repository.findAll()
                .map(mapper::toDto);
    }

    @Override
    public Mono<PuntoPrestamoDTO> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDto);
    }

    @Override
    public Mono<PuntoPrestamoDTO> save(PuntoPrestamoDTO dto) {
        PuntoPrestamo entity = mapper.toEntity(dto);
        return repository.save(entity)
                .map(mapper::toDto);
    }

    @Override
    public Mono<PuntoPrestamoDTO> update(Long id, PuntoPrestamoDTO dto) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setNombre(dto.getNombre());
                    existing.setDireccion(dto.getDireccion());
                    existing.setTelefono(dto.getTelefono());
                    existing.setActivo(dto.getActivo());
                    return repository.save(existing);
                })
                .map(mapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }
}


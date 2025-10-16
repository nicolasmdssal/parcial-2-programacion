package com.tuempresa.bicicletas.service.impl;

import com.tuempresa.bicicletas.dto.BicicletaDTO;
import com.tuempresa.bicicletas.mapper.BicicletaMapper;
import com.tuempresa.bicicletas.model.Bicicleta;
import com.tuempresa.bicicletas.repository.BicicletaRepository;
import com.tuempresa.bicicletas.service.BicicletaService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BicicletaServiceImpl implements BicicletaService {

    private final BicicletaRepository repository;
    private final BicicletaMapper mapper;

    public BicicletaServiceImpl(BicicletaRepository repository, BicicletaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Flux<BicicletaDTO> findAll() {
        return repository.findAll()
                .map(mapper::toDto);
    }

    @Override
    public Mono<BicicletaDTO> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDto);
    }

    @Override
    public Mono<BicicletaDTO> save(BicicletaDTO bicicletaDTO) {
        Bicicleta entity = mapper.toEntity(bicicletaDTO);
        return repository.save(entity)
                .map(mapper::toDto);
    }

    @Override
    public Mono<BicicletaDTO> update(Long id, BicicletaDTO bicicletaDTO) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setMarca(bicicletaDTO.getMarca());
                    existing.setModelo(bicicletaDTO.getModelo());
                    existing.setColor(bicicletaDTO.getColor());
                    existing.setDisponible(bicicletaDTO.getDisponible());
                    return repository.save(existing);
                })
                .map(mapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }
}


package com.tuempresa.bicicletas.repository;

import com.tuempresa.bicicletas.model.Bicicleta;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BicicletaRepository extends ReactiveCrudRepository<Bicicleta, Long> {
}


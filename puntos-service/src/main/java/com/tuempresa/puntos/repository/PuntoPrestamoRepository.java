package com.tuempresa.puntos.repository;

import com.tuempresa.puntos.model.PuntoPrestamo;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PuntoPrestamoRepository extends ReactiveCrudRepository<PuntoPrestamo, Long> {
}


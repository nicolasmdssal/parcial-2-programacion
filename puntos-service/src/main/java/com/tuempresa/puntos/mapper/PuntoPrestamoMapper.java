package com.tuempresa.puntos.mapper;

import com.tuempresa.puntos.dto.PuntoPrestamoDTO;
import com.tuempresa.puntos.model.PuntoPrestamo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PuntoPrestamoMapper {

    PuntoPrestamoMapper INSTANCE = Mappers.getMapper(PuntoPrestamoMapper.class);

    PuntoPrestamoDTO toDto(PuntoPrestamo punto);
    PuntoPrestamo toEntity(PuntoPrestamoDTO dto);
}


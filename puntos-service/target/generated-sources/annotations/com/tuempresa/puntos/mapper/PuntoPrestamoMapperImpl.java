package com.tuempresa.puntos.mapper;

import com.tuempresa.puntos.dto.PuntoPrestamoDTO;
import com.tuempresa.puntos.model.PuntoPrestamo;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-16T10:20:50-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.2 (Oracle Corporation)"
)
@Component
public class PuntoPrestamoMapperImpl implements PuntoPrestamoMapper {

    @Override
    public PuntoPrestamoDTO toDto(PuntoPrestamo punto) {
        if ( punto == null ) {
            return null;
        }

        PuntoPrestamoDTO puntoPrestamoDTO = new PuntoPrestamoDTO();

        puntoPrestamoDTO.setId( punto.getId() );
        puntoPrestamoDTO.setNombre( punto.getNombre() );
        puntoPrestamoDTO.setDireccion( punto.getDireccion() );
        puntoPrestamoDTO.setTelefono( punto.getTelefono() );
        puntoPrestamoDTO.setActivo( punto.getActivo() );

        return puntoPrestamoDTO;
    }

    @Override
    public PuntoPrestamo toEntity(PuntoPrestamoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PuntoPrestamo puntoPrestamo = new PuntoPrestamo();

        puntoPrestamo.setId( dto.getId() );
        puntoPrestamo.setNombre( dto.getNombre() );
        puntoPrestamo.setDireccion( dto.getDireccion() );
        puntoPrestamo.setTelefono( dto.getTelefono() );
        puntoPrestamo.setActivo( dto.getActivo() );

        return puntoPrestamo;
    }
}

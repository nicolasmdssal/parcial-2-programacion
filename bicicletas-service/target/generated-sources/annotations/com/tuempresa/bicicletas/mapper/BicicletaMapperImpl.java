package com.tuempresa.bicicletas.mapper;

import com.tuempresa.bicicletas.dto.BicicletaDTO;
import com.tuempresa.bicicletas.model.Bicicleta;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-16T09:58:14-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class BicicletaMapperImpl implements BicicletaMapper {

    @Override
    public BicicletaDTO toDto(Bicicleta bicicleta) {
        if ( bicicleta == null ) {
            return null;
        }

        BicicletaDTO bicicletaDTO = new BicicletaDTO();

        bicicletaDTO.setId( bicicleta.getId() );
        bicicletaDTO.setMarca( bicicleta.getMarca() );
        bicicletaDTO.setModelo( bicicleta.getModelo() );
        bicicletaDTO.setColor( bicicleta.getColor() );
        bicicletaDTO.setDisponible( bicicleta.getDisponible() );

        return bicicletaDTO;
    }

    @Override
    public Bicicleta toEntity(BicicletaDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Bicicleta bicicleta = new Bicicleta();

        bicicleta.setId( dto.getId() );
        bicicleta.setMarca( dto.getMarca() );
        bicicleta.setModelo( dto.getModelo() );
        bicicleta.setColor( dto.getColor() );
        bicicleta.setDisponible( dto.getDisponible() );

        return bicicleta;
    }
}

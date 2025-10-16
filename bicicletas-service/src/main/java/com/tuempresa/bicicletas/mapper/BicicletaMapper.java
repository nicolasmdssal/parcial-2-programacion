package com.tuempresa.bicicletas.mapper;

import com.tuempresa.bicicletas.dto.BicicletaDTO;
import com.tuempresa.bicicletas.model.Bicicleta;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BicicletaMapper {

    BicicletaMapper INSTANCE = Mappers.getMapper(BicicletaMapper.class);

    BicicletaDTO toDto(Bicicleta bicicleta);

    Bicicleta toEntity(BicicletaDTO dto);
}


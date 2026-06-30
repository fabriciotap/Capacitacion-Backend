package org.example.mapper;

import org.example.dto.CatalogoDto;
import org.example.entity.Catalogo;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CatalogoMaper {
    Catalogo toEntity(CatalogoDto catalogoDto);
    CatalogoDto toDto(Catalogo catalogo);

    List<Catalogo> toEntity(List<CatalogoDto> catalogoDtos);
    List<CatalogoDto> toDto(List<Catalogo> catalogos);
}

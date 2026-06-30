package org.example.mapper;

import org.example.dto.CatalogoNivelDto;
import org.example.entity.CatalogoNivel;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CatalogoNivelMapper {
    CatalogoNivel toEntity(CatalogoNivelDto catalogoNivelDto);
    CatalogoNivelDto toDto(CatalogoNivel catalogoNivel);

    List<CatalogoNivel> toEntity(List<CatalogoNivelDto> catalogoNivelDtos);
    List<CatalogoNivelDto> toDto(List<CatalogoNivel> catalogoNiveles);

}

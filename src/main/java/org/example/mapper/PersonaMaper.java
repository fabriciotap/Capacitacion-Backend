package org.example.mapper;

import org.example.dto.PersonaDto;
import org.example.entity.Persona;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonaMaper {
    Persona toEntity(PersonaDto personaDto);
    PersonaDto toDto(Persona persona);

    List<Persona> toEntity(List<PersonaDto> personaDtos);
    List<PersonaDto> toDto(List<Persona> personas);

}
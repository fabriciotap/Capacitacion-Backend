package org.example.service;

import org.example.dto.PersonaDto;
import org.example.dto.commons.Respuesta;
import org.example.entity.Persona;
import org.example.mapper.PersonaMaper;
import org.example.repository.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaService {

    @Autowired
    private PersonaRepository personaRepository;
    @Autowired
    private PersonaMaper personaMapper;
    public List<Persona> consultaPersonas() {
        try {
            return personaRepository.findAll();
        }catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Respuesta consultarPersonasPorEstado(String estado) {
        try {
            //return personaRepository.findAllByEstado(estado);
            return new Respuesta(Boolean.TRUE, personaRepository.findAllByEstado(estado).toString(), "PERSONAS CONSULTADAS EXITOSAMENTE");
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL CONSUETAR PERSONAS");
        }
    }

    public Respuesta guardar(PersonaDto personaDto) {
        try {
            Persona persona = personaMapper.toEntity(personaDto);
            personaRepository.save(persona);
            return new Respuesta(Boolean.TRUE, "PERSONA REGISTRA", "REGISTRO EXITOSO");
        } catch (Exception e) {
            e.printStackTrace();
            return new Respuesta(Boolean.FALSE, null, e.getMessage());
        }
    }


}
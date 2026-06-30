package org.example.repository;

import org.example.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonaRepository extends JpaRepository<Persona, Long> {

    List<Persona> findAllByEstado(String estado);


    Persona findByCedula(String cedula);


}
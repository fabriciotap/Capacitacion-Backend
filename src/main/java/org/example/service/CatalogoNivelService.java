package org.example.service;

import org.example.dto.CatalogoNivelDto;
import org.example.dto.commons.Respuesta;
import org.example.entity.CatalogoNivel;
import org.example.mapper.CatalogoNivelMapper;
import org.example.repository.CatalogoNivelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CatalogoNivelService {

    @Autowired
    private CatalogoNivelRepository catalogoNivelRepository;
    @Autowired
    private CatalogoNivelMapper catalogoNivelMapper;

    public List<CatalogoNivel> consultaCatalogoNiveles() {
        try {
            return catalogoNivelRepository.findAll();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Respuesta guardar(CatalogoNivelDto catalogoNivelDto) {
        try {
            CatalogoNivel catalogoNivel = catalogoNivelMapper.toEntity(catalogoNivelDto);
            catalogoNivelRepository.save(catalogoNivel);
            return new Respuesta(Boolean.TRUE, "CATALOGO NIVEL REGISTRADO", "REGISTRO EXITOSO");
        } catch (Exception e) {
            e.printStackTrace();
            return new Respuesta(Boolean.FALSE, null, e.getMessage());
        }
    }

    public Respuesta editar(CatalogoNivelDto catalogoNivelDto) {
        try {
            CatalogoNivel catalogoNivel = catalogoNivelMapper.toEntity(catalogoNivelDto);
            catalogoNivelRepository.save(catalogoNivel);
            return new Respuesta(Boolean.TRUE, "CATALOGO NIVEL EDITADO", "EDICION EXITOSA");
        } catch (Exception e) {
            e.printStackTrace();
            return new Respuesta(Boolean.FALSE, null, e.getMessage());
        }
    }

    public Respuesta eliminar(Long id) {
        try {
            catalogoNivelRepository.deleteById(id);
            return new Respuesta(Boolean.TRUE, "CATALOGO NIVEL ELIMINADO", "ELIMINACION EXITOSA");
        } catch (Exception e) {
            e.printStackTrace();
            return new Respuesta(Boolean.FALSE, null, e.getMessage());
        }
    }

}

package org.example.service;

import org.example.dto.CatalogoDto;
import org.example.dto.commons.Respuesta;
import org.example.entity.Catalogo;
import org.example.mapper.CatalogoMaper;
import org.example.repository.CatalogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CatalogoService {

    @Autowired
    private CatalogoRepository catalogoRepository;

    @Autowired
    private CatalogoMaper catalogoMapper;

    public List<Catalogo> consultaCatalogos() {
        try {
            return catalogoRepository.findAll();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Respuesta consultarCatalogosPorEstado(String estado) {
        try {
            List<Catalogo> catalogos = catalogoRepository.findAllByEstado(estado);
            return new Respuesta(Boolean.TRUE, catalogos.toString(), "CATALOGOS CONSULTADOS EXITOSAMENTE");
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL CONSULTAR CATALOGOS: " + e.getMessage());
        }
    }

    public Respuesta obtenerPorId(Long id) {
        try {
            Optional<Catalogo> catalogoOpt = catalogoRepository.findById(id);
            if (catalogoOpt.isPresent()) {
                return new Respuesta(Boolean.TRUE, catalogoMapper.toDto(catalogoOpt.get()).toString(), "CATALOGO ENCONTRADO");
            } else {
                return new Respuesta(Boolean.FALSE, null, "CATALOGO NO EXISTE");
            }
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL OBTENER CATALOGO: " + e.getMessage());
        }
    }

    public Respuesta guardar(CatalogoDto catalogoDto) {
        try {
            if (catalogoDto.getEstado() == null || catalogoDto.getEstado().trim().isEmpty()) {
                return new Respuesta(Boolean.FALSE, null, "EL ESTADO ES OBLIGATORIO");
            }
            if (catalogoDto.getDescripcion() == null || catalogoDto.getDescripcion().trim().isEmpty()) {
                return new Respuesta(Boolean.FALSE, null, "LA DESCRIPCION ES OBLIGATORIA");
            }

            Catalogo catalogo;
            if (catalogoDto.getId() != null) {
                // Update
                Optional<Catalogo> existeOpt = catalogoRepository.findById(catalogoDto.getId());
                if (!existeOpt.isPresent()) {
                    return new Respuesta(Boolean.FALSE, null, "EL CATALOGO A EDITAR NO EXISTE");
                }
                catalogo = existeOpt.get();
                catalogo.setEstado(catalogoDto.getEstado());
                catalogo.setDescripcion(catalogoDto.getDescripcion());
                catalogo.setUsuarioModificacion(catalogoDto.getUsuarioModificacion() != null ? catalogoDto.getUsuarioModificacion() : "SYSTEM");
                catalogo.setFechaModificacion(new Date());
            } else {
                // Create
                catalogo = catalogoMapper.toEntity(catalogoDto);
                if (catalogo.getUsuarioCreacion() == null) {
                    catalogo.setUsuarioCreacion(catalogoDto.getUsuarioCreacion() != null ? catalogoDto.getUsuarioCreacion() : "SYSTEM");
                }
                catalogo.setFechaCreacion(new Date());
            }

            Catalogo guardado = catalogoRepository.save(catalogo);
            return new Respuesta(guardado.getId(), catalogoMapper.toDto(guardado).toString(), "REGISTRO EXITOSO", Boolean.TRUE);
        } catch (Exception e) {
            e.printStackTrace();
            return new Respuesta(Boolean.FALSE, null, "ERROR AL GUARDAR CATALOGO: " + e.getMessage());
        }
    }

    public Respuesta eliminarFisico(Long id) {
        try {
            if (!catalogoRepository.existsById(id)) {
                return new Respuesta(Boolean.FALSE, null, "CATALOGO NO EXISTE");
            }
            catalogoRepository.deleteById(id);
            return new Respuesta(Boolean.TRUE, "CATALOGO ELIMINADO FISICAMENTE", "ELIMINACION FISICA EXITOSA");
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL ELIMINAR FISICAMENTE (INTEGRIDAD REFERENCIAL): " + e.getMessage());
        }
    }

    public Respuesta eliminarLogico(Long id, String usuarioModificacion) {
        try {
            Optional<Catalogo> catalogoOpt = catalogoRepository.findById(id);
            if (!catalogoOpt.isPresent()) {
                return new Respuesta(Boolean.FALSE, null, "CATALOGO NO EXISTE");
            }
            Catalogo catalogo = catalogoOpt.get();
            catalogo.setEstado("I"); // "I" representing Inactive / Logical Delete
            catalogo.setUsuarioModificacion(usuarioModificacion != null ? usuarioModificacion : "SYSTEM");
            catalogo.setFechaModificacion(new Date());
            catalogoRepository.save(catalogo);
            return new Respuesta(Boolean.TRUE, "CATALOGO ELIMINADO LOGICAMENTE", "ELIMINACION LOGICA EXITOSA");
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL ELIMINAR LOGICAMENTE: " + e.getMessage());
        }
    }
}

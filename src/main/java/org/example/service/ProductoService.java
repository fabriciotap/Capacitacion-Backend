package org.example.service;

import org.example.dto.ProductoDto;
import org.example.dto.commons.Respuesta;
import org.example.entity.Catalogo;
import org.example.entity.Producto;
import org.example.mapper.ProductoMaper;
import org.example.repository.CatalogoRepository;
import org.example.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CatalogoRepository catalogoRepository;

    @Autowired
    private ProductoMaper productoMapper;

    public List<Producto> consultaProductos() {
        try {
            return productoRepository.findAll();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Respuesta consultarProductosPorEstado(String estado) {
        try {
            List<Producto> productos = productoRepository.findAllByEstado(estado);
            return new Respuesta(Boolean.TRUE, productos.toString(), "PRODUCTOS CONSULTADOS EXITOSAMENTE");
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL CONSULTAR PRODUCTOS: " + e.getMessage());
        }
    }

    public Respuesta obtenerPorId(Long id) {
        try {
            Optional<Producto> productoOpt = productoRepository.findById(id);
            if (productoOpt.isPresent()) {
                return new Respuesta(Boolean.TRUE, productoMapper.toDto(productoOpt.get()).toString(),
                        "PRODUCTO ENCONTRADO");
            } else {
                return new Respuesta(Boolean.FALSE, null, "PRODUCTO NO EXISTE");
            }
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL OBTENER PRODUCTO: " + e.getMessage());
        }
    }

    public Respuesta guardar(ProductoDto productoDto) {
        try {
            // Validation of mandatory fields
            if (productoDto.getEstado() == null || productoDto.getEstado().trim().isEmpty()) {
                return new Respuesta(Boolean.FALSE, null, "EL ESTADO ES OBLIGATORIO");
            }
            if (productoDto.getNombre() == null || productoDto.getNombre().trim().isEmpty()) {
                return new Respuesta(Boolean.FALSE, null, "EL NOMBRE ES OBLIGATORIO");
            }
            if (productoDto.getPrecio() == null) {
                return new Respuesta(Boolean.FALSE, null, "EL PRECIO ES OBLIGATORIO");
            }
            if (productoDto.getTipoMedida() == null || productoDto.getTipoMedida().trim().isEmpty()) {
                return new Respuesta(Boolean.FALSE, null, "EL TIPO DE MEDIDA ES OBLIGATORIO");
            }
            if (productoDto.getStock() == null) {
                return new Respuesta(Boolean.FALSE, null, "EL STOCK ES OBLIGATORIO");
            }
            if (productoDto.getIdCatalogo() == null) {
                return new Respuesta(Boolean.FALSE, null, "EL CATALOGO ASOCIADO ES OBLIGATORIO");
            }

            // Referential integrity check
            Optional<Catalogo> catalogoOpt = catalogoRepository.findById(productoDto.getIdCatalogo());
            if (!catalogoOpt.isPresent()) {
                return new Respuesta(Boolean.FALSE, null, "EL CATALOGO ASOCIADO NO EXISTE EN LA BASE DE DATOS");
            }

            Producto producto;
            if (productoDto.getId() != null) {
                // Update
                Optional<Producto> existeOpt = productoRepository.findById(productoDto.getId());
                if (!existeOpt.isPresent()) {
                    return new Respuesta(Boolean.FALSE, null, "EL PRODUCTO A EDITAR NO EXISTE");
                }
                producto = existeOpt.get();
                producto.setEstado(productoDto.getEstado());
                producto.setNombre(productoDto.getNombre());
                producto.setDescripcion(productoDto.getDescripcion());
                producto.setPrecio(productoDto.getPrecio());
                producto.setTipoMedida(productoDto.getTipoMedida());
                producto.setStock(productoDto.getStock());
                producto.setCatalogo(catalogoOpt.get());
                producto.setUsuarioModificacion(
                        productoDto.getUsuarioModificacion() != null ? productoDto.getUsuarioModificacion() : "SYSTEM");
                producto.setFechaModificacion(new Date());
            } else {
                // Create
                producto = productoMapper.toEntity(productoDto);
                producto.setCatalogo(catalogoOpt.get()); // ensure full association
                if (producto.getUsuarioCreacion() == null) {
                    producto.setUsuarioCreacion(
                            productoDto.getUsuarioCreacion() != null ? productoDto.getUsuarioCreacion() : "SYSTEM");
                }
                producto.setFechaCreacion(new Date());
            }

            Producto guardado = productoRepository.save(producto);
            return new Respuesta(guardado.getId(), productoMapper.toDto(guardado).toString(), "REGISTRO EXITOSO",
                    Boolean.TRUE);
        } catch (Exception e) {
            e.printStackTrace();
            return new Respuesta(Boolean.FALSE, null, "ERROR AL GUARDAR PRODUCTO: " + e.getMessage());
        }
    }

    public Respuesta eliminar(Long id) {
        try {
            productoRepository.deleteById(id);
            return new Respuesta(Boolean.TRUE, "PRODUCTO ELIMINADO", "ELIMINACION EXITOSA");
        } catch (Exception e) {
            return new Respuesta(Boolean.FALSE, null, "ERROR AL ELIMINAR: " + e.getMessage());
        }
    }
}

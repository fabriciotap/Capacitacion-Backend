package org.example.mapper;

import org.example.dto.ProductoDto;
import org.example.entity.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductoMaper {

    @Mapping(source = "idCatalogo", target = "catalogo.id")
    Producto toEntity(ProductoDto productoDto);

    @Mapping(source = "catalogo.id", target = "idCatalogo")
    ProductoDto toDto(Producto producto);

    List<Producto> toEntity(List<ProductoDto> productoDtos);
    List<ProductoDto> toDto(List<Producto> productos);
}

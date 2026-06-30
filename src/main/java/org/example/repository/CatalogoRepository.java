package org.example.repository;

import org.example.entity.Catalogo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CatalogoRepository extends JpaRepository<Catalogo, Long> {
    List<Catalogo> findAllByEstado(String estado);
}

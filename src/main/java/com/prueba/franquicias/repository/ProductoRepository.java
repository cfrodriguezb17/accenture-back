package com.prueba.franquicias.repository;

import com.prueba.franquicias.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    @Query("SELECT p FROM Producto p " +
            "WHERE p.sucursal.franquicia.id = :franquiciaId " +
            "AND p.stock = (SELECT MAX(p2.stock) FROM Producto p2 WHERE p2.sucursal.id = p.sucursal.id)")
    List<Producto> findTopStockProductByFranquicia(Long franquiciaId);
}
package com.marketplace.marketplace_backend.repository;

import com.marketplace.marketplace_backend.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByVendedorId(Long vendedorId);
    List<Producto> findByCategoria(String categoria);
}
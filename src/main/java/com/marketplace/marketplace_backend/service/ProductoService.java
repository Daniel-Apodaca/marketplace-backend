package com.marketplace.marketplace_backend.service;

import com.marketplace.marketplace_backend.entity.Producto;
import com.marketplace.marketplace_backend.entity.Vendedor;
import com.marketplace.marketplace_backend.repository.ProductoRepository;
import com.marketplace.marketplace_backend.repository.VendedorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final VendedorRepository vendedorRepository;

    public ProductoService(ProductoRepository productoRepository,
                           VendedorRepository vendedorRepository) {
        this.productoRepository = productoRepository;
        this.vendedorRepository = vendedorRepository;
    }

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public List<Producto> obtenerPorVendedor(Long vendedorId) {
        return productoRepository.findByVendedorId(vendedorId);
    }

    public Producto guardar(Long vendedorId, Producto producto) {
        Vendedor vendedor = vendedorRepository.findById(vendedorId)
                .orElseThrow(() -> new RuntimeException("Vendedor no encontrado"));
        producto.setVendedor(vendedor);
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto productoNuevo) {
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        existente.setNombre(productoNuevo.getNombre());
        existente.setDescripcion(productoNuevo.getDescripcion());
        existente.setPrecio(productoNuevo.getPrecio());
        existente.setStock(productoNuevo.getStock());
        existente.setCategoria(productoNuevo.getCategoria());
        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
package com.marketplace.marketplace_backend.service;
import com.marketplace.marketplace_backend.dto.VendedorDTO;
import com.marketplace.marketplace_backend.entity.Vendedor;
import com.marketplace.marketplace_backend.repository.VendedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VendedorService {

    private final VendedorRepository vendedorRepository;

    //Constructor - Injeccion de dependencia de Springboot
    public VendedorService(VendedorRepository vendedorRepository) {
        this.vendedorRepository = vendedorRepository;
    }

    //Obtener todos los vendedores
    public List<Vendedor> obtenerTodos() {
        return vendedorRepository.findAll();
    }

    //Obtener vendedor por id
    public Optional<Vendedor> obtenerPorId(Long id) {
        return vendedorRepository.findById(id);
    }

    //Guardar nuevo vendedor
    public VendedorDTO guardar(Vendedor vendedor) {
        Vendedor guardado = vendedorRepository.save(vendedor);
        return new VendedorDTO(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getEmail(),
                guardado.getTelefono(),
                guardado.getFechaRegistro()
        );
    }

    //Actualizar vendedor
    public Vendedor actualizar(Long id, Vendedor vendedorNuevo) {
        Vendedor vendedorExistente = vendedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendedor no encontrado"));
        vendedorExistente.setNombre(vendedorNuevo.getNombre());
        vendedorExistente.setEmail(vendedorNuevo.getEmail());
        vendedorExistente.setTelefono(vendedorNuevo.getTelefono());
        return vendedorRepository.save(vendedorExistente);
    }

    public void eliminar(Long id) {
        vendedorRepository.deleteById(id);
    }

}

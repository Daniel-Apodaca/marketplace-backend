package com.marketplace.marketplace_backend.controller;

import com.marketplace.marketplace_backend.dto.VendedorDTO;
import com.marketplace.marketplace_backend.entity.Vendedor;
import com.marketplace.marketplace_backend.service.VendedorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vendedores")
@Tag(name = "Vendedores", description = "Gestión de vendedores del marketplace")
public class VendedorController {

    private final VendedorService vendedorService;

    public VendedorController(VendedorService vendedorService) {
        this.vendedorService = vendedorService;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los vendedores")
    public List<Vendedor> obtenerTodos() {
        return vendedorService.obtenerTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener vendedor por ID")
    public ResponseEntity<Vendedor> obtenerPorId(@PathVariable Long id) {
        return vendedorService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo vendedor")
    public ResponseEntity<VendedorDTO> crear(@RequestBody Vendedor vendedor) {
        VendedorDTO nuevo = vendedorService.guardar(vendedor);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar vendedor")
    public ResponseEntity<Vendedor> actualizar(@PathVariable Long id,
                                               @RequestBody Vendedor vendedor) {
        return ResponseEntity.ok(vendedorService.actualizar(id, vendedor));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar vendedor")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        vendedorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
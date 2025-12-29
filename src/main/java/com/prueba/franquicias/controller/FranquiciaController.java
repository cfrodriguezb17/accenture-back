package com.prueba.franquicias.controller;

import com.prueba.franquicias.model.*;
import com.prueba.franquicias.service.FranquiciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import com.prueba.franquicias.dto.*;

@RestController
@RequestMapping("/api/v1/franquicias")
public class FranquiciaController {

    @Autowired
    private FranquiciaService service;

    @PostMapping
    public ResponseEntity<Franquicia> crearFranquicia(@RequestBody FranquiciaDto dto) {
        return ResponseEntity.ok(service.agregarFranquicia(dto.getNombre()));
    }

    @PostMapping("/{id}/sucursales")
    public ResponseEntity<Sucursal> crearSucursal(@PathVariable Long id, @RequestBody SucursalDto dto) {
        return ResponseEntity.ok(service.agregarSucursal(id, dto.getNombre()));
    }

    @PostMapping("/sucursales/{idSucursal}/productos")
    public ResponseEntity<Producto> crearProducto(@PathVariable Long idSucursal,
            @RequestBody ProductoDto dto) {
        return ResponseEntity.ok(service.agregarProducto(idSucursal, dto.getNombre(), dto.getStock()));
    }

    @DeleteMapping("/productos/{idProducto}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long idProducto) {
        service.eliminarProducto(idProducto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/productos/{idProducto}/stock")
    public ResponseEntity<Producto> modificarStock(@PathVariable Long idProducto,
            @RequestBody ProductoDto dto) {
        return ResponseEntity.ok(service.modificarStock(idProducto, dto.getStock()));
    }

    @GetMapping("/{idFranquicia}/reporte-max-stock")
    public ResponseEntity<List<Producto>> reporteMaxStock(@PathVariable Long idFranquicia) {
        return ResponseEntity.ok(service.obtenerProductosMayorStock(idFranquicia));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Franquicia> modificarNombreFranquicia(@PathVariable Long id,
            @RequestBody FranquiciaDto dto) {
        return ResponseEntity.ok(service.modificarNombreFranquicia(id, dto.getNombre()));
    }

    @PatchMapping("/sucursales/{idSucursal}")
    public ResponseEntity<Sucursal> modificarNombreSucursal(@PathVariable Long idSucursal,
            @RequestBody SucursalDto dto) {
        return ResponseEntity.ok(service.modificarNombreSucursal(idSucursal, dto.getNombre()));
    }

    @PatchMapping("/productos/{idProducto}/nombre")
    public ResponseEntity<Producto> modificarNombreProducto(@PathVariable Long idProducto,
            @RequestBody ProductoDto dto) {
        return ResponseEntity.ok(service.modificarNombreProducto(idProducto, dto.getNombre()));
    }

}

package com.prueba.franquicias.controller;

import com.prueba.franquicias.model.*;
import com.prueba.franquicias.service.FranquiciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/franquicias")
public class FranquiciaController {

    @Autowired
    private FranquiciaService service;

    @PostMapping
    public ResponseEntity<Franquicia> crearFranquicia(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(service.agregarFranquicia(body.get("nombre")));
    }

    @PostMapping("/{id}/sucursales")
    public ResponseEntity<Sucursal> crearSucursal(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(service.agregarSucursal(id, body.get("nombre")));
    }

    @PostMapping("/sucursales/{idSucursal}/productos")
    public ResponseEntity<Producto> crearProducto(@PathVariable Long idSucursal,
            @RequestBody Map<String, String> body) {
        String nombre = (String) body.get("nombre");
        Integer stock = Integer.parseInt((String) body.get("stock"));
        return ResponseEntity.ok(service.agregarProducto(idSucursal, nombre, stock));
    }

    @DeleteMapping("/productos/{idProducto}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long idProducto) {
        service.eliminarProducto(idProducto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/productos/{idProducto}/stock")
    public ResponseEntity<Producto> modificarStock(@PathVariable Long idProducto,
            @RequestBody Map<String, Integer> body) {
        return ResponseEntity.ok(service.modificarStock(idProducto, body.get("stock")));
    }
}

package com.prueba.franquicias.service;

import com.prueba.franquicias.model.*;
import com.prueba.franquicias.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.prueba.franquicias.exception.NotFoundException;

import java.util.List;

@Service
public class FranquiciaService {
    @Autowired
    private FranquiciaRepository franquiciaRepository;
    @Autowired
    private SucursalRepository sucursalRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public Franquicia agregarFranquicia(String nombre) {
        Franquicia franquicia = new Franquicia();
        franquicia.setNombre(nombre);
        return franquiciaRepository.save(franquicia);
    }

    public Sucursal agregarSucursal(Long franquiciaId, String nombreSucursal) {
        Franquicia franquicia = franquiciaRepository.findById(franquiciaId)
                .orElseThrow(() -> new NotFoundException("Franquicia no encontrada"));
        Sucursal sucursal = new Sucursal();
        sucursal.setNombre(nombreSucursal);
        sucursal.setFranquicia(franquicia);
        return sucursalRepository.save(sucursal);
    }

    public Producto agregarProducto(Long sucursalId, String nombre, int stock) {
        Sucursal sucursal = sucursalRepository.findById(sucursalId)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setStock(stock);
        producto.setSucursal(sucursal);
        return productoRepository.save(producto);
    }

    public void eliminarProducto(Long productoId) {
        productoRepository.deleteById(productoId);
    }

    public Producto modificarStock(Long productoId, Integer nuevoStock) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        producto.setStock(nuevoStock);
        return productoRepository.save(producto);
    }

    public List<Producto> obtenerProductosMayorStock(Long franquiciaId) {
        return productoRepository.findTopStockProductByFranquicia(franquiciaId);
    }

    public Franquicia modificarNombreFranquicia(Long franquiciaId, String nombre) {
        Franquicia franquicia = franquiciaRepository.findById(franquiciaId)
                .orElseThrow(() -> new NotFoundException("Franquicia no encontrada"));
        franquicia.setNombre(nombre);
        return franquiciaRepository.save(franquicia);
    }

    public Sucursal modificarNombreSucursal(Long sucursalId, String nombre) {
        Sucursal sucursal = sucursalRepository.findById(sucursalId)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        sucursal.setNombre(nombre);
        return sucursalRepository.save(sucursal);
    }

    public Producto modificarNombreProducto(Long productoId, String nombre) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        producto.setNombre(nombre);
        return productoRepository.save(producto);
    }

}

package com.example.inventariocqrs.domain;

public class ProductoNotFoundException extends RuntimeException {

    public ProductoNotFoundException(String productoId) {
        super("Producto no encontrado: " + productoId);
    }
}
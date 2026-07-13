package com.example.almacen.domain.exception;

public class DuplicateCategoryException extends RuntimeException {
    public DuplicateCategoryException(String nombre) {
        super("La categoría '" + nombre + "' ya existe en el sistema.");
    }
}

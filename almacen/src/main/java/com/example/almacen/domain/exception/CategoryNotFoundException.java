package com.example.almacen.domain.exception;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(Long idCategoria) {

        super("La categoria con el ID "+idCategoria+" no existe.");
    }

}

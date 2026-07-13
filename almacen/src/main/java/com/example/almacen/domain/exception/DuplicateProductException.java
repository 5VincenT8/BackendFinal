package com.example.almacen.domain.exception;

public class DuplicateProductException extends RuntimeException {
    public DuplicateProductException(String nombre, String marca) {
        super("El producto "+ nombre + " con la marca "+ marca);
    }


}

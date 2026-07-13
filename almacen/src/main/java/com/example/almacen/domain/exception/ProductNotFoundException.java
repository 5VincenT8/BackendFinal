package com.example.almacen.domain.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long idProduct) {

        super("No se encontro el producto con el ID: "+idProduct);
    }

    public ProductNotFoundException(String nombreProduct, String marca) {

        super("No se encontro el producto con el nombre y marca: "+nombreProduct+" "+marca);
    }
}

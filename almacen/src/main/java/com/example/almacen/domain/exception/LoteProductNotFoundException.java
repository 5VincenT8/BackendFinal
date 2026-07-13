package com.example.almacen.domain.exception;

public class LoteProductNotFoundException extends RuntimeException {
    public LoteProductNotFoundException(Long idProduct, Long idLote) {

        super("El producto con el id "+idProduct+" con el numero de lote "+idLote+" no existe.");
    }
}

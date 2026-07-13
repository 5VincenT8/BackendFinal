package com.example.almacen.domain.exception;

public class DuplicateLoteException extends RuntimeException {
    public DuplicateLoteException(Long idProduct,Long idLote) {

        super("El producto con el ID "+ idProduct+" con el ID del lote "+idLote+" ." );

    }
}

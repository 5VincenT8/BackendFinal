package com.example.almacen.domain.port.in;

import com.example.almacen.domain.model.LoteProduct;

public interface LoteProductUseCase {

    void deleteByIdProductAndIdLote(Long idProduct, Long idLote);

    LoteProduct crearLote(LoteProduct loteProduct);

    void actualizarStock(Long idProducto, Long idLote, Integer nuevoStock);

}

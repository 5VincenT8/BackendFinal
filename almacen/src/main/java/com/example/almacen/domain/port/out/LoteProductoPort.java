package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface LoteProductoPort {

    LoteProduct saveLote(LoteProduct loteProduct);

    void actualizarStock(Long idProducto, Long idLote, Integer nuevoStock);
    void deleteByIdProductAndIdLote(Long idProduct, Long idLote);
    boolean existesByIdProductAndIdLote(Long idProduct, Long idLote);

    Integer obtenerStockTotal(Long idProducto);
}


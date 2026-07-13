package com.example.almacen.domain.port.in;

import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.model.ProductStock;
import com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse;

import java.util.List;

public interface InventarioUseCase {
    List<ProductStock> obtenerReporteGeneral();
    List<InventarioLote>findLotesByProducto(Long idProducto);
    List<InventarioLote>findAllLotes();
    List<InventarioLote>findAllLotesVencidos();
    List<InventarioLote> findLotesProximosAVencer(int dias);

    // Para consultas administrativas o de sistema
    LoteProduct buscarLote(Long idProducto, Long idLote);

    // Para correcciones o devoluciones de stock
    void devolverStock(Long idProducto, Long idLote, Integer cantidad);

}

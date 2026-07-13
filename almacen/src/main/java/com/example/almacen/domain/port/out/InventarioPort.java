package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.model.ProductStock;
import com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductoLoteResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface InventarioPort {

    List<InventarioLote> findLotesProximosAVencer(LocalDate fechaLimite);

    List<InventarioLote>findAllLotesVencidos();

    List<InventarioLote>findAllLotes();

    List<InventarioLote>findLotesByProducto(Long idProducto);

    List<ProductStock> obtenerReporteGeneral();

    List<LoteProduct> findLotesAptos(Long idProducto);

    void descontarStock(Long idProduct, Long idLote, Integer cantidad);

    void devolverStock(Long idProduct, Long idLote, Integer cantidad);
    LoteProduct buscarLote(Long idProducto, Long idLote);

}

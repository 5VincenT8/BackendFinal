package com.example.almacen.application;

import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.model.Product;
import com.example.almacen.domain.model.ProductStock;
import com.example.almacen.domain.port.in.InventarioUseCase;
import com.example.almacen.domain.port.out.InventarioPort;
import com.example.almacen.domain.port.out.LoteProductoPort;
import com.example.almacen.domain.port.out.ProductPort;
import com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class InventarioServices implements InventarioUseCase {

    private final LoteProductoPort loteProductoPort;
    private final ProductPort productPort;
    private final InventarioPort inventarioPort;

    public InventarioServices(LoteProductoPort loteProductoPort, ProductPort productPort
        ,InventarioPort inventarioPort) {
        this.loteProductoPort = loteProductoPort;
        this.productPort = productPort;
        this.inventarioPort= inventarioPort;
    }
/***************************************************************************************/

@Override
    public LoteProduct buscarLote(Long idProducto, Long idLote) {

        return inventarioPort.buscarLote(idProducto, idLote);
    }

    @Override
    public void devolverStock(Long idProducto, Long idLote, Integer cantidad) {
        // Aquí podrías agregar validaciones extra si fueran necesarias
        inventarioPort.devolverStock(idProducto, idLote, cantidad);
    }

    @Override
    public List<InventarioLote> findLotesProximosAVencer(int dias){

        java.time.LocalDate fechaLimite= java.time.LocalDate.now().plusDays(dias);

        return inventarioPort.findLotesProximosAVencer(fechaLimite);
    }


    @Override
    public
    List<InventarioLote> findAllLotesVencidos(){
        return inventarioPort.findAllLotesVencidos();
    }

    @Override
    public List<InventarioLote>findAllLotes(){
        return inventarioPort.findAllLotes();
    }

    @Override
    public List<InventarioLote> findLotesByProducto(Long idProducto){
        return inventarioPort.findLotesByProducto(idProducto);
    }

    @Override
    public List<ProductStock> obtenerReporteGeneral(){
        return inventarioPort.obtenerReporteGeneral();
    }


}

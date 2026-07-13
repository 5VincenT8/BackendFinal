package com.example.almacen.application;


import com.example.almacen.domain.exception.LoteProductNotFoundException;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.port.in.LoteProductUseCase;
import com.example.almacen.domain.port.out.LoteProductoPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LoteProductService implements LoteProductUseCase {


    private final LoteProductoPort loteProductoPort;

    public LoteProductService(LoteProductoPort loteProductoPort) {
        this.loteProductoPort = loteProductoPort;
    }
/*******************************************************************/

    @Override
    public void deleteByIdProductAndIdLote(Long idProduct, Long idLote){
        if(!loteProductoPort.existesByIdProductAndIdLote(idProduct,idLote)){
            throw new LoteProductNotFoundException(idProduct,idLote);
        }
        loteProductoPort.deleteByIdProductAndIdLote(idProduct,idLote);
    }

    @Override
    public void actualizarStock(Long idProducto, Long idLote, Integer nuevoStock) {
        // Validación de negocio: El stock no puede ser negativo
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo para el producto: " + idProducto);
        }

        // Llamada al puerto de salida (el adaptador que ya codificaste)
        loteProductoPort.actualizarStock(idProducto, idLote, nuevoStock);
    }


    @Override
    public LoteProduct crearLote(LoteProduct loteProduct) {
        // Seteamos la fecha de creación antes de guardar
        loteProduct.setFechaCreacionLote(LocalDateTime.now());

        // Aquí podrías validar que la fecha de vencimiento sea futura
        return loteProductoPort.saveLote(loteProduct);
    }
}

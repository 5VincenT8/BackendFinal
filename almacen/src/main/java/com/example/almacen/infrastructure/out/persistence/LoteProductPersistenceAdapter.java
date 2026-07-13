package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.DuplicateLoteException;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.port.out.LoteProductoPort;
import com.example.almacen.infrastructure.out.entity.LoteProductJpaEntity;
import com.example.almacen.infrastructure.out.repository.LoteProductJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class LoteProductPersistenceAdapter implements LoteProductoPort {

    private final LoteProductJpaRepository loteProductJpaRepository;

    public LoteProductPersistenceAdapter(LoteProductJpaRepository loteProductJpaRepository) {
        this.loteProductJpaRepository = loteProductJpaRepository;
    }




    @Override
    public boolean existesByIdProductAndIdLote(Long idProduct, Long idLote) {
        return loteProductJpaRepository.existsByIdProductAndIdLote(idProduct, idLote);
    }

    @Override
    public void deleteByIdProductAndIdLote(Long idProduct, Long idLote){
        loteProductJpaRepository.deleteByIdProductAndIdLote(idProduct,idLote);
    }

    @Override
    public Integer obtenerStockTotal(Long idProducto) {
        Integer total = loteProductJpaRepository.sumStockByProductId(idProducto);
        return (total != null) ? total : 0; // Si no hay lotes, el stock es 0
    }

    @Override
    public void actualizarStock(Long idProducto, Long idLote, Integer nuevoStock) {
        loteProductJpaRepository.updateStock(idProducto, idLote, nuevoStock);
    }



    @Override
    public LoteProduct saveLote(LoteProduct loteProduct){
        if(loteProductJpaRepository.existsByIdProductAndIdLote(loteProduct.getIdProduct(), loteProduct.getIdLote())){
            throw new DuplicateLoteException(loteProduct.getIdProduct(), loteProduct.getIdLote());
        }

        LoteProductJpaEntity entity=toEntity(loteProduct);
        LoteProductJpaEntity saved=loteProductJpaRepository.save(entity);
        return toDomain(saved);
    }


    private LoteProductJpaEntity toEntity(LoteProduct loteProduct){
        LoteProductJpaEntity entity = new LoteProductJpaEntity();

        entity.setIdProduct(loteProduct.getIdProduct());
        entity.setIdLote(loteProduct.getIdLote());
        entity.setFechaVencimiento(loteProduct.getFechaVencimiento());
        entity.setStockLote(loteProduct.getStockLoteUnidad());
        entity.setFechaCreacionLote(loteProduct.getFechaCreacionLote());
        return entity;
    }

    private LoteProduct toDomain(LoteProductJpaEntity entity){
        LoteProduct domain = new LoteProduct();
        domain.setIdLote(entity.getIdLote());
        domain.setIdProduct(entity.getIdProduct());
        domain.setStockLoteUnidad(entity.getStockLote());
        domain.setFechaCreacionLote(entity.getFechaCreacionLote());
        domain.setFechaVencimiento(entity.getFechaVencimiento());
        return domain;
    }
}
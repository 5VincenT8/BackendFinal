package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.LoteProductNotFoundException;
import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.model.ProductStock;
import com.example.almacen.domain.port.out.InventarioPort;
import com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse;
import com.example.almacen.infrastructure.out.entity.LoteProductId;
import com.example.almacen.infrastructure.out.entity.LoteProductJpaEntity;
import com.example.almacen.infrastructure.out.repository.InventarioJpaRepository;
import com.example.almacen.infrastructure.out.repository.LoteProductJpaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Component
public class InventarioProductPersistenceAdapter implements InventarioPort {

    private final InventarioJpaRepository inventarioJpaRepository;
    private final LoteProductJpaRepository loteProductJpaRepository;

    public InventarioProductPersistenceAdapter(InventarioJpaRepository inventarioJpaRepository
        ,LoteProductJpaRepository loteProductJpaRepository ) {

        this.inventarioJpaRepository = inventarioJpaRepository;
        this.loteProductJpaRepository = loteProductJpaRepository;
    }
/***********************************************************************************/

    @Override
    public LoteProduct buscarLote(Long idProducto, Long idLote) {
        // Usamos la llave compuesta para encontrar la entidad
        LoteProductId id = new LoteProductId(idProducto, idLote);

        return loteProductJpaRepository.findById(id)
                .map(this::toDomain) // Convertimos la entidad a tu modelo de dominio
                .orElseThrow(() -> new RuntimeException("Lote no encontrado"));
    }

    @Override
    @Transactional
    public void devolverStock(Long idProducto, Long idLote, Integer cantidad) {
        LoteProductJpaEntity lote = loteProductJpaRepository.findById(new LoteProductId(idProducto, idLote))
                .orElseThrow(() -> new RuntimeException("Lote no encontrado"));

        // Sumamos al stock existente
        lote.setStockLote(lote.getStockLote() + cantidad);
        loteProductJpaRepository.save(lote);
    }

    @Override
    public List<LoteProduct> findLotesAptos(Long idProducto){
        // Usamos el método que ya definiste en tu LoteProductJpaRepository
        return loteProductJpaRepository.findAptos(idProducto).stream()
                .map(this::toDomain) // Necesitas este mapper
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public  void descontarStock(Long idProduct, Long idLote, Integer cantidad){
        LoteProductJpaEntity lote = loteProductJpaRepository.findById(
                new LoteProductId(idProduct,idLote))
                .orElseThrow(()->new LoteProductNotFoundException(idProduct,idLote));

        Integer nuevoStock= lote.getStockLote()-cantidad;
        loteProductJpaRepository.updateStock(idProduct, idLote, nuevoStock);
    }

    @Override
    public List<InventarioLote>findLotesProximosAVencer(LocalDate fechaLimite){
        return inventarioJpaRepository.findLotesProximosAVencer(fechaLimite)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<InventarioLote>findAllLotesVencidos(){
        return inventarioJpaRepository.findAllLotesVencidos()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<InventarioLote>findAllLotes(){
        return inventarioJpaRepository.findAllLotes()
                .stream()
                .map(this::toDomain)
                .toList();
    }


    @Override
    public List<InventarioLote>findLotesByProducto(Long idProducto){
          return  inventarioJpaRepository.findLotesByProducto(idProducto)
                  .stream()
                  .map(this::toDomain)
                  .toList();

    }

    @Override
    public List<ProductStock> obtenerReporteGeneral(){
        return inventarioJpaRepository.obtenerReporteGeneral()
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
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

    private InventarioLote toDomain(InventarioLoteResponse dto) {
        InventarioLote domain = new InventarioLote();
        domain.setIdProduct(dto.idProduct());
        domain.setNombreProduct(dto.nombreProduct());
        domain.setIdLote(dto.idLote());
        domain.setFechaVencimiento(dto.fechaVencimiento());
        domain.setStockLote(dto.stockLote());
        domain.setStockLoteCaja(dto.stockLoteCaja());
        domain.setStockLoteCajon(dto.stockLoteCajon());
        return domain;
    }

    private ProductStock toDomain(ProductStockResponse dto) {
        ProductStock domain = new ProductStock();
        domain.setIdProduct(dto.idProduct());
        domain.setNombre(dto.nombre());
        domain.setMarca(dto.marca());
        domain.setPrecioUnidad(dto.precioUnidad());
        domain.setStockTotal(dto.stockTotal());
        domain.setNombreCategoria(dto.nombreCategoria());
        domain.setTotalCajas(dto.totalCajas());
        domain.setTotalCajones(dto.totalCajones());
        return domain;
    }
}

package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.VentaFailException;
import com.example.almacen.domain.model.*;
import com.example.almacen.domain.port.out.VentaPort;
import com.example.almacen.infrastructure.out.entity.DetallesVentasJpaEntity;
import com.example.almacen.infrastructure.out.entity.VentaJpaEntity;
import com.example.almacen.infrastructure.out.repository.DetallesVentaJpaRepository;
import com.example.almacen.infrastructure.out.repository.VentaJpaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class VentaPersistenceAdapter implements VentaPort {
    private final VentaJpaRepository ventaJpaRepository;
    private final DetallesVentaJpaRepository detallesVentaJpaRepository;

    public VentaPersistenceAdapter(VentaJpaRepository ventaJpaRepository,
                                   DetallesVentaJpaRepository detallesVentaJpaRepository) {
        this.ventaJpaRepository = ventaJpaRepository;
        this.detallesVentaJpaRepository = detallesVentaJpaRepository;
    }


    @Override
    public  List<Venta> findAllVentas(){
        return ventaJpaRepository.findAll().stream()
                .map(entity -> {
                    // 1. Buscamos los detalles correspondientes al ID de esta venta en particular
                    List<DetallesVenta> detallesVentas = detallesVentaJpaRepository
                            .findByIdVenta(entity.getIdVenta()).stream()
                            .map(this::toDetalleDomain)
                            .collect(Collectors.toList());

                    // 2. Mapeamos la entidad a dominio pasándole sus respectivos detalles
                    return toVentaDomain(entity, detallesVentas);
                })
                .toList();
    }

    @Override
    public Optional<Venta> findByIdVenta(Long idVenta){
        return ventaJpaRepository.findById(idVenta)
                .map(entity ->{
                    List<DetallesVenta> detallesVentas = detallesVentaJpaRepository.
                            findByIdVenta(idVenta).stream()
                            .map(this::toDetalleDomain)
                            .collect(Collectors.toList());
                    return toVentaDomain(entity,detallesVentas);
                });
    }

    @Override
    @Transactional
    public Venta saveVenta(Venta venta){

        if (venta.getDetallesVentas() == null || venta.getDetallesVentas().isEmpty()) {
            throw new VentaFailException("Error: No se pueden registrar ventas sin productos (detalles).");
        }

        System.out.println("VALOR DE ESTADO EN DOMINIO: " + venta.getEstado());
        VentaJpaEntity ventaEntity= toVentaEntity(venta);
        System.out.println("VALOR DE ESTADO EN ENTIDAD: " + ventaEntity.getEstado());

        VentaJpaEntity ventaGuardada= ventaJpaRepository.save(ventaEntity);

        List<DetallesVenta> detallesDomainGuardados= null;



        if(venta.getDetallesVentas()!=null && !venta.getDetallesVentas().isEmpty()){
            List<DetallesVentasJpaEntity> detallesEntities= venta.getDetallesVentas()
                    .stream().map(detalle-> toDetalleEntity(detalle,ventaGuardada.getIdVenta()))
                    .collect(Collectors.toList());

            List<DetallesVentasJpaEntity> detellesGuardados= detallesVentaJpaRepository.saveAll(detallesEntities);

            detallesDomainGuardados= detellesGuardados.stream()
                    .map(this::toDetalleDomain).collect(Collectors.toList());

        }

        return  toVentaDomain(ventaGuardada, detallesDomainGuardados);
    }


    private VentaJpaEntity toVentaEntity(Venta venta){
        VentaJpaEntity entity = new VentaJpaEntity();

        entity.setIdVenta(venta.getIdVenta());
        entity.setIdCliente(venta.getIdCliente());


        entity.setTipoDocumento(venta.getTipoDocumento().name());

        if (venta.getTipoBoleta() != null) {
            entity.setIdBoleta(venta.getTipoBoleta().getIdBoleta());
        }


        if (venta.getTipoPago() != null) {
            entity.setIdPago(venta.getTipoPago().getIdPago());
        }

        if (venta.getFechaEmision() != null) {
            entity.setFechaEmision(venta.getFechaEmision());
        }

        entity.setMontoGravado(venta.getMontoGravado());
        entity.setMontoIgv(venta.getMontoIgv());
        entity.setMontoTotal(venta.getMontoTotal());
        entity.setIdUsuario(venta.getIdUsuario());
        entity.setEstado(venta.getEstado());


        entity.setSerie(venta.getSerie());
        entity.setCorrelativo(venta.getCorrelativo());


        System.out.println("DEBUG FINAL - Entidad lista con estado: " + entity.getEstado());
        return entity;
    }

    private DetallesVentasJpaEntity toDetalleEntity(DetallesVenta detalle , Long idVentaGenerado){

        DetallesVentasJpaEntity entity = new DetallesVentasJpaEntity();

        entity.setIdVenta(idVentaGenerado);
        entity.setIdProducto(detalle.getIdProducto());
        entity.setIdLote(detalle.getIdLote());
        entity.setTipoUnidad(detalle.getTipoUnidad());
        entity.setCantProducto(detalle.getCantProducto()); // Garantizamos que no sea null
        entity.setPrecioUnitario(detalle.getPrecioUnitario());
        entity.setSubTotal(detalle.getSubTotal());

        return entity;
    }

    private Venta toVentaDomain(VentaJpaEntity entity, List<DetallesVenta> detallesVentasDomain){
        Venta domain = new Venta();

        domain.setIdVenta(entity.getIdVenta());
        domain.setIdCliente(entity.getIdCliente());


        domain.setTipoDocumento(TipoNombreDocumentoIdentidad.valueOf(entity.getTipoDocumento()));

        domain.setSerie(entity.getSerie());
        domain.setCorrelativo(entity.getCorrelativo());

        domain.setTipoBoleta(new TipoBoleta(entity.getIdBoleta(), null));
        domain.setTipoPago(new TipoPago(entity.getIdPago(), null));

        domain.setMontoGravado(entity.getMontoGravado());
        domain.setMontoIgv(entity.getMontoIgv());
        domain.setMontoTotal(entity.getMontoTotal());
        domain.setIdUsuario(entity.getIdUsuario());


        domain.setFechaEmision(entity.getFechaEmision());

        domain.setEstado(entity.getEstado());
        domain.setDetallesVentas(detallesVentasDomain);

        return domain;
    }


    private DetallesVenta toDetalleDomain(DetallesVentasJpaEntity entity){
        return  new DetallesVenta(
                entity.getIdVenta(),
                entity.getIdProducto(),
                entity.getIdLote(),
                entity.getTipoUnidad(),
                entity.getCantProducto(),
                entity.getPrecioUnitario(),
                entity.getSubTotal()
        );
    }
}

package com.example.almacen.infrastructure.out.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@Entity
@Table(name = "Detalles_venta")
public class DetallesVentasJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Long idDetalle;

    @Column(name = "id_venta_fk",nullable = false)
    private Long idVenta;


    @Column(name="id_producto_fk",nullable = false)
    private Long idProducto;

    @Column(name = "id_lote", nullable = false)
    private Long idLote;

    @Column(name = "tipo_unidad")
    private String tipoUnidad;

    @Column(name = "cant_producto", nullable = false)
    private Integer cantProducto;

    @Column(name="precio_unitario",nullable = false, precision = 12, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "sub_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal subTotal;



    @ManyToOne
    @JoinColumn(name = "id_venta_fk",insertable = false,updatable = false)
    private VentaJpaEntity venta;

    @ManyToOne
    @JoinColumn(name = "id_producto_fk",insertable = false,updatable = false)
    private ProductJpaEntity producto;


    public DetallesVentasJpaEntity(Long idVentaGenerado, Long idProducto, Integer cantProducto,
                                   BigDecimal precioUnitario, BigDecimal subTotal) {
    }

    public DetallesVentasJpaEntity() {
    }

    public DetallesVentasJpaEntity(Long idDetalle, Long idVenta, Long idProducto, Long idLote, Integer cantProducto,
                                   BigDecimal precioUnitario, BigDecimal subTotal) {
        this.idDetalle = idDetalle;
        this.idVenta = idVenta;
        this.idProducto = idProducto;
        this.idLote = idLote;
        this.cantProducto = cantProducto;
        this.precioUnitario = precioUnitario;
        this.subTotal = subTotal;
    }



}
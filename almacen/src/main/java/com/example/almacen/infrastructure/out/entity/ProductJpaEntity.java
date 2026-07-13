package com.example.almacen.infrastructure.out.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Products", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"nombre", "marca"})
})
public class ProductJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_product", nullable = false)
    private Long idProduct;

    @Column(nullable = false)
    private  String nombre;

    @Column(nullable = false)
    private String marca;


    private String descripcion;

    @Column(name = "id_categoria_fk", nullable = false)
    private Long idCategoria;


    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioUnidad;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioCaja;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioCajon;

    private Long unidad_caja;

    private Long caja_cajon;

    @Column(name="fecha_creacion_product", nullable = false)
    private LocalDateTime fechaCreacionProduct;

    @ManyToOne
    @JoinColumn(name="id_categoria_fk",insertable = false,updatable = false)
    private CategoriaJpaEntity categoria;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<LoteProductJpaEntity> product;

    @OneToMany(mappedBy = "producto",fetch = FetchType.LAZY)
    private List<DetallesVentasJpaEntity> producto;


    public ProductJpaEntity(Long idProduct, String nombre, String marca,
                            String descripcion, Long idCategoria, BigDecimal precioUnidad,
                            BigDecimal precioCaja, BigDecimal precioCajon,
                            Long unidad_caja, Long caja_cajon,
                            LocalDateTime fechaCreacionProduct) {
        this.idProduct = idProduct;
        this.nombre = nombre;
        this.marca = marca;
        this.descripcion = descripcion;
        this.idCategoria = idCategoria;
        this.precioUnidad = precioUnidad;
        this.precioCaja = precioCaja;
        this.precioCajon = precioCajon;
        this.unidad_caja = unidad_caja;
        this.caja_cajon = caja_cajon;
        this.fechaCreacionProduct = fechaCreacionProduct;
    }
}
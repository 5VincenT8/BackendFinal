package com.example.almacen.infrastructure.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="LOTE")
@IdClass(LoteProductId.class)
public class LoteProductJpaEntity {

    @Id
    @Column(name = "id_product_fk",nullable = false)
    private Long idProduct;

    @Id
    @Column(name = "id_lote", nullable = false)
    private Long idLote;

    @Column(name ="fecha_vencimiento", nullable = false )
    private LocalDate fechaVencimiento;

    @Column(name = "stock_lote_unidad",nullable = false)
    private Integer stockLote;

    @Column(name = "fecha_creacion_lote")
    private LocalDateTime fechaCreacionLote;


    @ManyToOne
    @JoinColumn(name= "id_product_fk",insertable = false,nullable = false)
    private ProductJpaEntity product;

}
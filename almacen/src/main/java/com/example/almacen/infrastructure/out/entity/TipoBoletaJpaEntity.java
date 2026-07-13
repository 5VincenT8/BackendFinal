package com.example.almacen.infrastructure.out.entity;

import com.example.almacen.domain.model.TipoBoletaNombre;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Tipo_Boleta")
public class TipoBoletaJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_boleta")
    private Integer idBoleta;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false)
    private TipoBoletaNombre nombre;

    @OneToMany(mappedBy = "boleta",fetch = FetchType.LAZY)
    List<VentaJpaEntity> ventas;

    public TipoBoletaJpaEntity() {
    }

    public TipoBoletaJpaEntity(TipoBoletaNombre nombre) {

        this.nombre = nombre;
    }

    public TipoBoletaJpaEntity(Integer idBoleta, TipoBoletaNombre nombre) {
        this.idBoleta = idBoleta;
        this.nombre = nombre;
    }

    public Integer getIdBoleta() {
        return idBoleta;
    }

    public void setIdBoleta(Integer idBoleta) {
        this.idBoleta = idBoleta;
    }

    public TipoBoletaNombre getNombre() {
        return nombre;
    }

    public void setNombre(TipoBoletaNombre nombre) {
        this.nombre = nombre;
    }
}

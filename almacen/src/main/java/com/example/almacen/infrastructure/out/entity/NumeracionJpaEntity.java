package com.example.almacen.infrastructure.out.entity;

import com.example.almacen.domain.model.TipoBoleta;
import com.example.almacen.domain.model.TipoBoletaNombre;
import jakarta.persistence.*;

@Entity
@Table(name = "numeracion")
public class NumeracionJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_boleta")
    private TipoBoletaNombre tipoBoleta;

    private String serie;
    @Column(name = "ultimo_numero")
    private Integer ultimoNumero;
    public NumeracionJpaEntity() {
    }

    public NumeracionJpaEntity(Long id, TipoBoletaNombre tipoBoleta, String serie, Integer ultimoNumero) {
        this.id = id;
        this.tipoBoleta = tipoBoleta;
        this.serie = serie;
        this.ultimoNumero = ultimoNumero;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoBoletaNombre getTipoBoleta() {
        return tipoBoleta;
    }

    public void setTipoBoleta(TipoBoletaNombre tipoBoleta) {
        this.tipoBoleta = tipoBoleta;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Integer getUltimoNumero() {
        return ultimoNumero;
    }

    public void setUltimoNumero(Integer ultimoNumero) {
        this.ultimoNumero = ultimoNumero;
    }
}

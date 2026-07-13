package com.example.almacen.infrastructure.out.entity;

import com.example.almacen.domain.model.TipoPagoNombre;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Tipo_Pago")
public class TipoPagoJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Integer idPago;

    @Enumerated(EnumType.STRING)
    @Column(unique = true,nullable = false)
    private TipoPagoNombre nombrePago;

    @OneToMany(mappedBy = "pago", fetch = FetchType.LAZY)
    List<VentaJpaEntity> pago;

    public TipoPagoJpaEntity(Integer idPago, TipoPagoNombre nombrePago) {
        this.idPago = idPago;
        this.nombrePago = nombrePago;
    }

    public TipoPagoJpaEntity(TipoPagoNombre nombrePago) {
        this.nombrePago = nombrePago;
    }

    public TipoPagoJpaEntity() {
    }

    public Integer getIdPago() {
        return idPago;
    }

    public void setIdPago(Integer idPago) {
        this.idPago = idPago;
    }

    public TipoPagoNombre getNombrePago() {
        return nombrePago;
    }

    public void setNombrePago(TipoPagoNombre nombrePago) {
        this.nombrePago = nombrePago;
    }
}
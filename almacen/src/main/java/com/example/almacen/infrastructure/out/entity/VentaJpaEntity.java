package com.example.almacen.infrastructure.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@Entity
@Table(name = "Venta")
public class VentaJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private Long idVenta;

    @Column(name = "id_cliente_fk")
    private Long idCliente;



    @Column(name = "tipo_documento", nullable = false)
    private String tipoDocumento;

    @Column(name = "serie")
    private String serie;

    @Column(name = "correlativo")
    private Integer correlativo;


    @Column(name = "id_boleta_fk", nullable = false)
    private Integer idBoleta;

    @Column(name = "id_pago_fk", nullable = false)
    private Integer idPago;

    @Column(name = "monto_gravado", precision = 12, scale = 2)
    private BigDecimal montoGravado;

    @Column(name = "monto_igv", precision = 12, scale = 2)
    private BigDecimal montoIgv;

    @Column(name = "monto_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal montoTotal;

    @Column(name = "id_usuario_fk", nullable = false)
    private Long idUsuario;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDateTime fechaEmision;

    @Column(name = "estado", nullable = false)
    private String estado;

    @OneToMany(mappedBy = "venta", fetch = FetchType.LAZY)
    List<DetallesVentasJpaEntity> detallesVenta;

    @ManyToOne
    @JoinColumn(name = "id_boleta_fk", insertable = false, updatable = false)
    private TipoBoletaJpaEntity boleta;

    @ManyToOne
    @JoinColumn(name = "id_pago_fk", insertable = false, updatable = false)
    private TipoPagoJpaEntity pago;

    @ManyToOne
    @JoinColumn(name = "id_usuario_fk", insertable = false, updatable = false)
    private UsuarioRoleJpaEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_cliente_fk",insertable = false, updatable = false)
    private ClienteJpaEntity cliente;

    public VentaJpaEntity() {
    }


}

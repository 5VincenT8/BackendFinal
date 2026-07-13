package com.example.almacen.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Venta {

    private Long idVenta;
    private Long idCliente;

    private TipoNombreDocumentoIdentidad tipoDocumento;


    private String serie;
    private Integer correlativo;

    private TipoBoleta tipoBoleta;
    private TipoPago tipoPago;
    private BigDecimal montoGravado;
    private BigDecimal montoIgv;
    private BigDecimal montoTotal;
    private Long idUsuario;
    private LocalDateTime fechaEmision;
    private String estado;
    private List<DetallesVenta> detallesVentas;
}


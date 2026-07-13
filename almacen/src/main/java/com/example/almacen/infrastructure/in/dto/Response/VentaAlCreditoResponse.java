package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.comprobante.VentaAlCredito;

import java.math.BigDecimal;
import java.util.Date;

public record VentaAlCreditoResponse(
        Integer cuota,
        Date fecha_de_pago,
        BigDecimal importe
) {

    public static VentaAlCreditoResponse from(VentaAlCredito ventaAlCredito) {


        return new VentaAlCreditoResponse(
                ventaAlCredito.getCuota(),
                ventaAlCredito.getFecha_de_pago(),
                ventaAlCredito.getImporte()
        );

    }
}
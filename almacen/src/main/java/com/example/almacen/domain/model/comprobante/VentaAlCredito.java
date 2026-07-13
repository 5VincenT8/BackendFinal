package com.example.almacen.domain.model.comprobante;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VentaAlCredito {
    Integer cuota;
    Date fecha_de_pago;
    BigDecimal importe;
}

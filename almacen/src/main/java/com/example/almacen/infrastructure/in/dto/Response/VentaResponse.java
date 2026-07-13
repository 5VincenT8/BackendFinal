package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.Venta;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record VentaResponse(

        Long idVenta,
        Long idCliente,
        String serie,
        Integer correlativo,
        String tipoDocumento,
        BigDecimal montoGravado,
        BigDecimal montoIgv,
        BigDecimal montoTotal,
        String estado,
        LocalDateTime fechaEmision,
        List<DetalleVentaResponse> detalles
) {
    public static VentaResponse from(Venta venta){

        List<DetalleVentaResponse> detallesResponse = venta.getDetallesVentas().stream()
                .map(d -> new DetalleVentaResponse(
                        d.getIdProducto(),
                        d.getTipoUnidad(),
                        d.getCantProducto(),
                        d.getPrecioUnitario(),
                        d.getSubTotal()
                ))
                .collect(Collectors.toList());

        return new VentaResponse(
                venta.getIdVenta(),
                venta.getIdCliente(),
                venta.getSerie(),
                venta.getCorrelativo(),
                venta.getTipoDocumento().name(),
                venta.getMontoGravado(),
                venta.getMontoIgv(),
                venta.getMontoTotal(),
                venta.getEstado(),
                venta.getFechaEmision(),
                detallesResponse
        );
    }
}

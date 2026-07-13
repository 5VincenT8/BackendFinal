package com.example.almacen.infrastructure.in.controller;

import com.example.almacen.domain.model.*;
import com.example.almacen.domain.port.in.VentaUseCase;
import com.example.almacen.infrastructure.in.dto.Request.ProductRequest;
import com.example.almacen.infrastructure.in.dto.Request.VentaRequest;
import com.example.almacen.infrastructure.in.dto.Response.VentaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/almacen/ventas")
public class VentaController {

    private final VentaUseCase ventaUseCase;

    public VentaController(VentaUseCase ventaUseCase) {
        this.ventaUseCase = ventaUseCase;
    }

/*****************************************************************/

    @GetMapping("/all")
    public  ResponseEntity<List<VentaResponse>> obtenerAllVentas(){
        List<Venta> ventas = ventaUseCase.findAllVentas();

        List<VentaResponse> response = ventas.stream()
                .map(VentaResponse::from) // Mapea cada Venta usando tu método existente
                .toList();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/anular")
    public ResponseEntity<Map<String, String>> anular(@PathVariable Long id) {
        ventaUseCase.anularVenta(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Venta anulada correctamente"));
    }


    @GetMapping("/{id}")
    public ResponseEntity<VentaResponse> obtenerVenta(@PathVariable Long id) {
        Venta venta = ventaUseCase.findByIdVenta(id);
        VentaResponse response = VentaResponse.from(venta);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<VentaResponse> crearVenta(@RequestBody VentaRequest request){
        Venta venta= toDomain(request);
        venta.getDetallesVentas().forEach(d -> {
            System.out.println("DEBUG FINAL: ID Producto: " + d.getIdProducto() +
                    " | Tipo Unidad: '" + d.getTipoUnidad() + "'");
        });
        Venta created= ventaUseCase.crearVenta(venta);
        return ResponseEntity.status(HttpStatus.CREATED).body(VentaResponse.from(created));
    }


    private Venta toDomain(VentaRequest request) {
        Venta venta = new Venta();


        venta.setIdVenta(null);
        venta.setIdCliente(request.idCliente());
        venta.setTipoDocumento(request.tipoDocumento());
        venta.setTipoBoleta(new TipoBoleta(request.idBoleta(), null));
        venta.setTipoPago(new TipoPago(request.idPago(), null));

        venta.setIdUsuario(request.idUsuario());


        if (request.detalles() != null) {
            List<DetallesVenta> detallesDomain = request.detalles().stream()
                    .map(d -> {
                            DetallesVenta det = new DetallesVenta(); // Constructor vacío
                            det.setIdProducto(d.idProducto());
                            det.setTipoUnidad(d.tipoUnidad()); // Asignación explícita
                            det.setCantProducto(d.cantProducto());
                            return det;
                    })
                    .toList();
            venta.setDetallesVentas(detallesDomain);

        }

        return venta;
    }
}

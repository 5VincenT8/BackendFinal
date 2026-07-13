package com.example.almacen.infrastructure.in.controller;


import com.example.almacen.domain.model.InventarioLote;
import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.model.ProductStock;
import com.example.almacen.domain.port.in.InventarioUseCase;
import com.example.almacen.domain.port.out.InventarioPort;
import com.example.almacen.infrastructure.in.dto.Response.InventarioLoteResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductStockResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/almacen/inventario")
public class InventarioController {


    private final InventarioUseCase inventarioUseCase;
    public InventarioController( InventarioUseCase inventarioUseCase) {

        this.inventarioUseCase=inventarioUseCase;
    }
/*********************************************************************************/

    @GetMapping("/lote")
    public ResponseEntity<LoteProduct> obtenerLote(@RequestParam Long idProd, @RequestParam Long idLote) {
        return ResponseEntity.ok(inventarioUseCase.buscarLote(idProd, idLote));
    }

    @PostMapping("/devolver")
    public ResponseEntity<String> devolverStock(@RequestParam Long idProd,
                                                @RequestParam Long idLote,
                                                @RequestParam Integer cant) {
        inventarioUseCase.devolverStock(idProd, idLote, cant);
        return ResponseEntity.ok("Stock devuelto correctamente.");
    }


    @GetMapping("/lotes/proximos-vencer/{dias}")
    public ResponseEntity<List<InventarioLoteResponse>> getLotesProximosVencer(@PathVariable int dias) {
        List<InventarioLote> lotesAVencer = inventarioUseCase.findLotesProximosAVencer(dias);

        List<InventarioLoteResponse> responses = lotesAVencer.stream()
                .map(InventarioLoteResponse::from).toList();

        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }



    @GetMapping("/lotes/vencidos")
    public ResponseEntity<List<InventarioLoteResponse>> getAllLotesVencidos(){
        List<InventarioLote> lotesVencidos=inventarioUseCase.findAllLotesVencidos();

        List<InventarioLoteResponse> responses = lotesVencidos.stream()
                .map(InventarioLoteResponse::from).toList();
        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }


    @GetMapping("/lotes/all")
    public ResponseEntity<List<InventarioLoteResponse>> getAllLotes() {
        List<InventarioLote> allLotes= inventarioUseCase.findAllLotes();

        List<InventarioLoteResponse> responses = allLotes.stream()
                .map(InventarioLoteResponse::from).toList();
        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }


    @GetMapping("/lote/{idProduct}")
    public ResponseEntity<List<InventarioLoteResponse>> getLotesByIdProduct(@PathVariable Long idProduct){
        List<InventarioLote> lotes=inventarioUseCase.findLotesByProducto(idProduct);

        List<InventarioLoteResponse> responses = lotes.stream()
                .map(InventarioLoteResponse::from).toList();

        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }

    @GetMapping("/stockTotal")
    public ResponseEntity<List<ProductStockResponse>> getStockTotal() {
        List<ProductStock> productStock =inventarioUseCase.obtenerReporteGeneral();
        List<ProductStockResponse> response = productStock.stream()
                .map(ProductStockResponse::from)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}

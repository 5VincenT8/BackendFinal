package com.example.almacen.infrastructure.in.controller;


import com.example.almacen.domain.model.LoteProduct;
import com.example.almacen.domain.port.in.LoteProductUseCase;
import com.example.almacen.infrastructure.in.dto.Request.ProductLoteRequest;
import com.example.almacen.infrastructure.in.dto.Response.ProductoLoteResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/almacen/lotes")
public class LoteProductController {


    private final LoteProductUseCase createLoteUseCase;

    public LoteProductController(LoteProductUseCase createLoteUseCase) {
        this.createLoteUseCase = createLoteUseCase;
    }
/*****************************************************************************/

    @DeleteMapping("/{idProduct}/{idLote}")
        public ResponseEntity<Void> deleteLote(
            @PathVariable Long idProduct,
            @PathVariable Long idLote) {

        createLoteUseCase.deleteByIdProductAndIdLote(idProduct, idLote);
        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/{idProducto}/{idLote}/stock")
    public ResponseEntity<Void> actualizarStock(
            @PathVariable Long idProducto,
            @PathVariable Long idLote,
            @RequestParam Integer nuevoStock) {

        createLoteUseCase.actualizarStock(idProducto, idLote, nuevoStock);

        return ResponseEntity.noContent().build();
    }


    @PostMapping
    public ResponseEntity<ProductoLoteResponse> crearLote(@RequestBody ProductLoteRequest request) {

        LoteProduct lote= toDomain(request);
        LoteProduct creado = createLoteUseCase.crearLote(lote);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductoLoteResponse.from(creado));
    }


    private LoteProduct toDomain(ProductLoteRequest request){

        LoteProduct domain = new LoteProduct();
        domain.setIdProduct(request.idProduct());
        domain.setIdLote(request.idLote());
        domain.setFechaVencimiento(request.fechaVencimiento());
        domain.setStockLoteUnidad(request.stockLote());

        return domain;
    }

}

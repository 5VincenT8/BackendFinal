package com.example.almacen.infrastructure.in.controller;


import com.example.almacen.domain.model.Product;
import com.example.almacen.domain.port.in.ProductUseCase;
import com.example.almacen.infrastructure.in.dto.Request.ProductRequest;
import com.example.almacen.infrastructure.in.dto.Response.ProductResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/almacen/products")
public class ProductoController {

    private  final ProductUseCase productUseCase;

    public ProductoController(ProductUseCase productUseCase) {
        this.productUseCase = productUseCase;
    }
    /*///////////////////////////////////////////////////////////////*/



    @DeleteMapping("/{idProduct}")
    public ResponseEntity<Void> deleteById(@PathVariable Long idProduct){
        productUseCase.deleteById(idProduct);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idProduct}")
    public  ResponseEntity<ProductResponse> update(@PathVariable Long idProduct, @RequestBody ProductRequest request){
        Product product= toDomain(request);
        Product updated=productUseCase.update(idProduct,product);
        return ResponseEntity.ok(ProductResponse.from(updated));
    }


    @GetMapping("/all")
    public  ResponseEntity<List<ProductResponse>> getAllProduct(){
        List<ProductResponse> products=productUseCase.findAllProduct().stream()
                .map(ProductResponse::from)
                .toList();
        return  ResponseEntity.ok(products);
    }


    @GetMapping("/nombreProduct")
    public ResponseEntity<List<ProductResponse>> getByNombrePoduct(@RequestParam String nombre){
        List<Product> products= productUseCase.findByNombreProduct(nombre);
        List<ProductResponse> response = products.stream()
                .map(ProductResponse::from)
                .toList();

        return ResponseEntity.ok(response);}

    @GetMapping("/{idProduct}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long idProduct){
        Product product= productUseCase.findByIdProductos(idProduct);
        return  ResponseEntity.status(HttpStatus.OK).body(ProductResponse.from(product));
    }


    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request){
        Product product= toDomain(request);
        Product created= productUseCase.crear(product);
        return  ResponseEntity.status(HttpStatus.CREATED).body(ProductResponse.from(created));

    }

    private Product toDomain(ProductRequest request){
        return new Product(null, request.nombreProducto(), request.marca(), request.descripcion(),
                request.idCategoria(),request.precioUnidad(),request.precioCaja(),
                request.precioCajon(),request.unidad_caja()
                , request.caja_cajon(), null);
    }
}

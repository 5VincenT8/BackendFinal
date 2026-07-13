package com.example.almacen.infrastructure.in.controller;

import com.example.almacen.domain.model.Categoria;
import com.example.almacen.domain.port.in.CategoriaUseCase;
import com.example.almacen.infrastructure.in.dto.Request.CategoriaRequest;
import com.example.almacen.infrastructure.in.dto.Response.CategoriaResponse;
/*import jakarta.validation.Valid;*/
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/almacen/categoria")
public class CategoriaController {

    private final CategoriaUseCase categoriaUseCase;

    public CategoriaController(CategoriaUseCase categoriaUseCase) {
        this.categoriaUseCase = categoriaUseCase;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> crear( @RequestBody CategoriaRequest request) {
        Categoria categoria = toDomain(request);
        Categoria creada = categoriaUseCase.crearCategoria(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoriaResponse.from(creada));
    }

    private Categoria toDomain(CategoriaRequest request){
        return new Categoria(null, request.nombreCategoria());
    }
}

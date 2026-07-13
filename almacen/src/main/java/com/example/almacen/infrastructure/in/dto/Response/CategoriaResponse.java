package com.example.almacen.infrastructure.in.dto.Response;

import com.example.almacen.domain.model.Categoria;

public record CategoriaResponse(

        Long idCategoria,
        String nombreCategoria
) {

    public static CategoriaResponse from(Categoria categoria){
        return  new CategoriaResponse(
                categoria.getIdCategoria(),
                categoria.getNombreCategoria()
        );
    }
}

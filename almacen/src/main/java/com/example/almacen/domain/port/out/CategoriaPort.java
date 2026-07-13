package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.Categoria;

public interface CategoriaPort {

    Categoria saveCategoria(Categoria categoria);

}

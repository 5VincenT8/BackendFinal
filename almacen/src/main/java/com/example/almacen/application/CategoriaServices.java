package com.example.almacen.application;

import com.example.almacen.domain.model.Categoria;
import com.example.almacen.domain.port.in.CategoriaUseCase;
import com.example.almacen.domain.port.out.CategoriaPort;
import org.springframework.stereotype.Service;

@Service
public class CategoriaServices implements CategoriaUseCase {

    private final CategoriaPort categoriaPort;

    public CategoriaServices(CategoriaPort categoriaPort) {
        this.categoriaPort = categoriaPort;
    }

    @Override
    public Categoria crearCategoria(Categoria categoria) {
        return categoriaPort.saveCategoria(categoria);
    }
}

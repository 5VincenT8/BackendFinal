package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.DuplicateCategoryException;
import com.example.almacen.domain.model.Categoria;
import com.example.almacen.domain.port.out.CategoriaPort;
import com.example.almacen.infrastructure.out.entity.CategoriaJpaEntity;
import com.example.almacen.infrastructure.out.repository.CategoriaJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class CategoriaPersistenceAdapter implements CategoriaPort {

    private final CategoriaJpaRepository categoriaJpaRepository;

    public CategoriaPersistenceAdapter(CategoriaJpaRepository categoriaJpaRepository){
        this.categoriaJpaRepository=categoriaJpaRepository;
    }

    @Override
    public Categoria saveCategoria(Categoria categoria){
        String nombreNormalizado= categoria.getNombreCategoria().trim().replaceAll("\\s+", " ").toUpperCase();
        if(categoriaJpaRepository.existsByNombreCategoria(nombreNormalizado)){
            throw new DuplicateCategoryException(categoria.getNombreCategoria());
        }
        categoria.setNombreCategoria(nombreNormalizado);
        CategoriaJpaEntity entity=toEntity(categoria);
        CategoriaJpaEntity saved=categoriaJpaRepository.save(entity);
        return toDomain(saved);

    }



    private CategoriaJpaEntity toEntity(Categoria categoria){
        return  new CategoriaJpaEntity(
                categoria.getIdCategoria(),
                categoria.getNombreCategoria()
        );
    }


    private Categoria toDomain (CategoriaJpaEntity entity){
        return new Categoria(
                entity.getIdCategoria(),
                entity.getNombreCategoria()
        );
    }
}

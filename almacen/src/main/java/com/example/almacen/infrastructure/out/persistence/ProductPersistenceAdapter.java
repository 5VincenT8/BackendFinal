package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.exception.CategoryNotFoundException;
import com.example.almacen.domain.exception.DuplicateProductException;
import com.example.almacen.domain.model.Product;
import com.example.almacen.domain.port.out.ProductPort;
import com.example.almacen.infrastructure.out.entity.ProductJpaEntity;
import com.example.almacen.infrastructure.out.repository.CategoriaJpaRepository;
import com.example.almacen.infrastructure.out.repository.ProductJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductPersistenceAdapter implements ProductPort {

    private final ProductJpaRepository jpaRepository;
    private final CategoriaJpaRepository categoriaJpaRepository;
    public ProductPersistenceAdapter(ProductJpaRepository jpaRepository, CategoriaJpaRepository categoriaJpaRepository) {

        this.jpaRepository = jpaRepository;
        this.categoriaJpaRepository=categoriaJpaRepository;
    }
/***********************************************/

    @Override
    public void deleteById(Long idProduct){
        jpaRepository.deleteById(idProduct);
    }


    @Override
    public boolean existsByNombreProductAndMarca(String nombreProduct,String marca){
        return jpaRepository.existsByNombreAndMarca(nombreProduct,marca);
    }

    @Override
    public boolean existsById(Long idProduct){
        return jpaRepository.existsById(idProduct);
    }

    @Override
    public List<Product> findAllProduct(){
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public List<Product> findByNombreProduct(String nombre){
        return jpaRepository.findByNombreContainingIgnoreCase(nombre)
                .stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Product> findByIdProductos(Long idProducts){
        return jpaRepository.findById(idProducts).map(this::toDomain);
    }


    @Override
    public Product save(Product product) {
        String nombreNormalizado=product.getNombreProduct().trim().replaceAll("\\s+", " ").toUpperCase();
        String marcaNormalizada= product.getMarca().trim().replaceAll("\\s+", " ").toUpperCase();
        if(jpaRepository.existsByNombreAndMarca(nombreNormalizado,marcaNormalizada)){
            throw new DuplicateProductException(nombreNormalizado, marcaNormalizada);
        }
        if(!categoriaJpaRepository.existsByIdCategoria(product.getIdCategoria())){
            throw  new CategoryNotFoundException(product.getIdCategoria());
        }

        product.setMarca(marcaNormalizada);
        product.setNombreProduct(nombreNormalizado);

        ProductJpaEntity entity=  toEntity(product);
        ProductJpaEntity saved = jpaRepository.save(entity);
        return  toDomain(saved);
    }


    private ProductJpaEntity toEntity(Product product) {
        return new ProductJpaEntity(
                product.getIdProduct(),
                product.getNombreProduct(),
                product.getMarca(),
                product.getDescripcion(),
                product.getIdCategoria(),
                product.getPrecioUnidad(),
                product.getPrecioCaja(),
                product.getPrecioCajon(),
                product.getUnidad_caja(),
                product.getCaja_cajon(),
                product.getFechaCreacionProduct()
        );
    }

    private Product toDomain(ProductJpaEntity entity) {
        return new Product(
                entity.getIdProduct(),
                entity.getNombre(),
                entity.getMarca(),
                entity.getDescripcion(),
                entity.getIdCategoria(),
                entity.getPrecioUnidad(),
                entity.getPrecioCaja(),
                entity.getPrecioCajon(),
                entity.getUnidad_caja(),
                entity.getCaja_cajon(),
                entity.getFechaCreacionProduct()
        );
    }
}

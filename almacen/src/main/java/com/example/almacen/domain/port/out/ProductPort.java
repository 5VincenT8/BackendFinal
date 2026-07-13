package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductPort {

    void deleteById(Long idProduct);
    boolean existsByNombreProductAndMarca(String nombreProduct,String marca);
    boolean existsById(Long idProduct);
    List<Product> findAllProduct();
    List<Product>  findByNombreProduct(String nombreProduct);
    Optional<Product> findByIdProductos(Long idProducts);
    Product save(Product product);

}

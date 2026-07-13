package com.example.almacen.domain.port.in;

import com.example.almacen.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductUseCase {
    Product crear(Product product);
    Product findByIdProductos(Long idProducts);
    List<Product> findByNombreProduct(String nombreProduct);
    List<Product> findAllProduct();
    Product update(Long idProduct, Product product);
    void deleteById(Long idProduct);
}

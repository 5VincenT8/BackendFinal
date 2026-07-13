package com.example.almacen.application;

import com.example.almacen.domain.exception.DuplicateProductException;
import com.example.almacen.domain.exception.ProductNotFoundException;
import com.example.almacen.domain.model.Product;
import com.example.almacen.domain.port.in.ProductUseCase;
import com.example.almacen.domain.port.out.ProductPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService implements ProductUseCase {

    private final ProductPort productPort;

    public ProductService(ProductPort productPort) {
        this.productPort = productPort;
    }
    /*//////////////////////////////////////////////////////////////////////////////////////////////////////////////////*/

    @Override
    public void deleteById(Long idProduct){
        if(!productPort.existsById(idProduct)){
            throw new ProductNotFoundException(idProduct);
        }
        productPort.deleteById(idProduct);
    }

    @Override
    public  Product update(Long idProduct, Product product) {

        Product existente = productPort.findByIdProductos(idProduct)
                .orElseThrow(() -> new  ProductNotFoundException(idProduct));

        String nuevoNombre = product.getNombreProduct().trim().replaceAll("\\s+", " ")
                .toUpperCase();
        String nuevaMarca = product.getMarca().trim().replaceAll("\\s+", " ")
                .toUpperCase();

        boolean nombreCambio = !existente.getNombreProduct().equals(nuevoNombre);
        boolean marcaCambio = !existente.getMarca().equals(nuevaMarca);

        if (nombreCambio || marcaCambio){
            if (productPort.existsByNombreProductAndMarca(nuevoNombre, nuevaMarca)) {
                throw new DuplicateProductException(nuevoNombre, nuevaMarca);
            }
        }

        existente.setIdProduct(idProduct);
        existente.setNombreProduct(nuevoNombre);
        existente.setMarca(nuevaMarca);
        existente.setDescripcion(product.getDescripcion());
        existente.setIdCategoria(product.getIdCategoria());
        existente.setPrecioUnidad(product.getPrecioUnidad());
        existente.setPrecioCaja(product.getPrecioCaja());
        existente.setPrecioCajon(product.getPrecioCajon());
        existente.setUnidad_caja(product.getUnidad_caja());
        existente.setCaja_cajon(product.getCaja_cajon());
        return productPort.save(existente);
    }

    @Override
    public List<Product> findAllProduct(){
        return productPort.findAllProduct();
    }

    @Override
    public List<Product> findByNombreProduct(String term){

        if(term==null || term.trim().length()<3){
            return List.of();
        }
        return productPort.findByNombreProduct(term.trim().toUpperCase());
    }

    @Override
    public Product findByIdProductos(Long idProduct){
        return productPort.findByIdProductos(idProduct)
                .orElseThrow(()-> new ProductNotFoundException(idProduct));
    }


    @Override
    public Product crear(Product product){
        product.setFechaCreacionProduct(LocalDateTime.now());
        return  productPort.save(product);
    }


}

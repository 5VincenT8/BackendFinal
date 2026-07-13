package com.example.almacen.domain.port.in;

import com.example.almacen.domain.model.Cliente;
import com.example.almacen.domain.model.Product;

import java.util.List;

public interface ClienteUseCase {
    Cliente crearCliente(Cliente cliente);
    Cliente findByIdCliente(Long idCliente);
    Cliente update(Long id, Cliente cliente);

    List<Cliente> findAllClient();
}

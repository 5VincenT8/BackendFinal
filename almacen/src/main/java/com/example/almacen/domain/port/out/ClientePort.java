package com.example.almacen.domain.port.out;

import com.example.almacen.domain.model.Cliente;
import com.example.almacen.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ClientePort {
    Cliente saveCliente(Cliente cliente);

    Optional<Cliente> findByIdCliente(Long idCliente);

    List<Cliente> findAllClient();
}

package com.example.almacen.application;


import com.example.almacen.domain.exception.ClienteNotFoundException;
import com.example.almacen.domain.exception.ProductNotFoundException;
import com.example.almacen.domain.model.Cliente;
import com.example.almacen.domain.port.in.ClienteUseCase;
import com.example.almacen.domain.port.out.ClientePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ClienteService implements ClienteUseCase {

    private final ClientePort clientePort;

    @Override
    public List<Cliente> findAllClient(){
        return  clientePort.findAllClient();
    }

    @Override
    public Cliente findByIdCliente(Long idCliente){
        return clientePort.findByIdCliente(idCliente)
                .orElseThrow(()->new ClienteNotFoundException("no se encontro el cliente"));
    }

    @Override
    public Cliente crearCliente(Cliente cliente){
        cliente.setFechaCreacionCliente(LocalDateTime.now());
        return clientePort.saveCliente(cliente);
    }

    @Override
    public  Cliente update(Long idCliente, Cliente cliente){
        cliente.setFechaActualizacionCliente(LocalDateTime.now());
        return clientePort.saveCliente(cliente);
    }
}

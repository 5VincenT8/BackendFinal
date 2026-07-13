package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.Cliente;
import com.example.almacen.domain.model.Product;
import com.example.almacen.domain.port.out.ClientePort;
import com.example.almacen.infrastructure.out.entity.ClienteJpaEntity;
import com.example.almacen.infrastructure.out.repository.ClienteJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class ClientePersistenceAdapter implements ClientePort {
    private final ClienteJpaRepository clienteJpaRepository;


    @Override
    public List<Cliente> findAllClient(){
        return  clienteJpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Cliente> findByIdCliente(Long idCliente){
        return clienteJpaRepository.findById(idCliente).map(this::toDomain);
    }

    @Override
    public Cliente saveCliente(Cliente cliente){
        String nombreClienteNormalizado=cliente.getNombreCliente().trim().
                replaceAll("\\s+", " ").toUpperCase();

        cliente.setNombreCliente(nombreClienteNormalizado);

        ClienteJpaEntity entity= toEntity(cliente);
        ClienteJpaEntity saved=clienteJpaRepository.save(entity);
        return  toDomain(saved);
    }


    private ClienteJpaEntity toEntity(Cliente cliente){
        return new ClienteJpaEntity(
                cliente.getIdCliente(),
                cliente.getNombreCliente(),
                cliente.getNumeroDNI(),
                cliente.getNumeroRUC(),
                cliente.getRazonSocial(),
                cliente.getDireccion(),
                cliente.getEmail(),
                cliente.getFechaCreacionCliente(),
                cliente.getFechaActualizacionCliente()
        );
    }

    private Cliente toDomain(ClienteJpaEntity entity){
        return new Cliente(
            entity.getIdCliente(),
                entity.getNombreCliente(),
                entity.getNumeroDNI(),
                entity.getNumeroRUC(),
                entity.getRazonSocial(),
                entity.getDireccion(),
                entity.getEmail(),
                entity.getFechaCreacionCliente(),
                entity.getFechaActualizacionCliente()
        );
    }
}

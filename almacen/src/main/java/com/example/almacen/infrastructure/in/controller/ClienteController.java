package com.example.almacen.infrastructure.in.controller;

import com.example.almacen.domain.model.Cliente;
import com.example.almacen.domain.port.in.ClienteUseCase;
import com.example.almacen.infrastructure.in.dto.Request.ClienteRequest;
import com.example.almacen.infrastructure.in.dto.Response.ClienteResponse;
import com.example.almacen.infrastructure.in.dto.Response.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/almacen/clientes")
public class ClienteController {

    private final ClienteUseCase clienteUseCase;

    @GetMapping("/all")
    public ResponseEntity<List<ClienteResponse>> allCliente(){
        List<ClienteResponse> clientes=clienteUseCase.findAllClient().stream()
                .map(ClienteResponse::from)
                .toList();
        return  ResponseEntity.ok(clientes);
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> crearCliente(@RequestBody ClienteRequest request){
        Cliente cliente=toDomain(request);
        Cliente created=clienteUseCase.crearCliente(cliente);
        return  ResponseEntity.status(HttpStatus.CREATED).body(ClienteResponse.from(created));
    }

    private Cliente toDomain(ClienteRequest request){
        Cliente cliente= new Cliente();

        cliente.setIdCliente(null);
        cliente.setNombreCliente(request.nombreCliente());
        cliente.setNumeroDNI(request.numeroDNI());
        cliente.setNumeroRUC(request.numeroRUC());
        cliente.setRazonSocial(request.razonSocial());
        cliente.setDireccion(request.direccion());
        cliente.setEmail(request.email());
        cliente.setFechaCreacionCliente(null);
        cliente.setFechaActualizacionCliente(null);
        return cliente;
    }
}

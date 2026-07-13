package com.example.almacen.domain.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

     Long idCliente;
     String nombreCliente;
     String numeroDNI;
     String numeroRUC;
     String razonSocial;
     String direccion;
     String email;
     LocalDateTime fechaCreacionCliente;
     LocalDateTime fechaActualizacionCliente;
}

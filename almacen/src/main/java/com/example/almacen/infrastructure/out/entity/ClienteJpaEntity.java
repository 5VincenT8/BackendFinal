package com.example.almacen.infrastructure.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="cliente")
public class ClienteJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    Long idCliente;

    @Column(name = "nombre_cliente")
    String nombreCliente;

    @Column(name= "numero_DNI")
    String numeroDNI;

    @Column(name = "numero_RUC")
    String numeroRUC;

    @Column(name = "razon_social")
    String razonSocial;


    String direccion;

    String email;

    @Column(name = "fecha_creacion_cliente")
    LocalDateTime fechaCreacionCliente;

    @Column(name = "fecha_actualizacion_cliente")
    LocalDateTime fechaActualizacionCliente;

    @OneToMany(mappedBy ="cliente",fetch = FetchType.LAZY)
    List<VentaJpaEntity> venta;

    public ClienteJpaEntity(Long idCliente, String nombreCliente, String numeroDNI, String numeroRUC,
                            String razonSocial, String direccion, String email,
                            LocalDateTime fechaCreacionCliente, LocalDateTime fechaActualizacionCliente) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.numeroDNI = numeroDNI;
        this.numeroRUC = numeroRUC;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
        this.email = email;
        this.fechaCreacionCliente = fechaCreacionCliente;
        this.fechaActualizacionCliente = fechaActualizacionCliente;
    }
}

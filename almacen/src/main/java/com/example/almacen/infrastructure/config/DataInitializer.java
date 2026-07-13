package com.example.almacen.infrastructure.config;

import com.example.almacen.domain.model.TipoBoletaNombre;
import com.example.almacen.domain.model.TipoPagoNombre;
import com.example.almacen.infrastructure.out.entity.NumeracionJpaEntity;
import com.example.almacen.infrastructure.out.entity.TipoBoletaJpaEntity;
import com.example.almacen.infrastructure.out.entity.TipoPagoJpaEntity;
import com.example.almacen.infrastructure.out.repository.NumeracionJpaRepository;
import com.example.almacen.infrastructure.out.repository.TipoBoletaJpaRepository;
import com.example.almacen.infrastructure.out.repository.TipoPagoJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;


@Component
public class DataInitializer implements CommandLineRunner {
    private final TipoBoletaJpaRepository tipoBoletaRepository;
    public final TipoPagoJpaRepository tipoPagoJpaRepository;
    public final NumeracionJpaRepository numeracionJpaRepository;

    public DataInitializer(TipoBoletaJpaRepository tipoBoletaRepository,
                           TipoPagoJpaRepository tipoPagoJpaRepository, NumeracionJpaRepository numeracionJpaRepository) {
        this.tipoBoletaRepository = tipoBoletaRepository;
        this.tipoPagoJpaRepository = tipoPagoJpaRepository;
        this.numeracionJpaRepository = numeracionJpaRepository;
    }


    @Override
    public void run(String... args) throws  Exception{
        // Recorremos los valores de tu Enum (RUC, BOLETA_ELECTRONICA)
        for (TipoBoletaNombre nombre : TipoBoletaNombre.values()) {
            // Si no existe en la base de datos, lo creamos
            Optional<TipoBoletaJpaEntity> existe = tipoBoletaRepository.findByNombre(nombre);

            if (existe.isEmpty()) {
                TipoBoletaJpaEntity nuevaBoleta = new TipoBoletaJpaEntity(nombre);
                tipoBoletaRepository.save(nuevaBoleta);
                System.out.println("Configuración: Tipo de boleta '" + nombre + "' inicializado.");
            }

            // 2. INICIALIZAR NUMERACIÓN

            if (numeracionJpaRepository.findByTipoBoleta(nombre).isEmpty()) {
                NumeracionJpaEntity numeracion = new NumeracionJpaEntity();
                numeracion.setTipoBoleta(nombre);
                // Si es BOLETA -> B001, si es FACTURA -> F001
                switch (nombre) {
                    case BOLETA:
                        numeracion.setSerie("B001");
                        break;
                    case FACTURA:
                        numeracion.setSerie("F001");
                        break;
                    case NOTA_CREDITO_BOLETA:
                        numeracion.setSerie("BC01"); // Empieza con B porque anula Boletas
                        break;
                    case NOTA_CREDITO_FACTURA:
                        numeracion.setSerie("FC01"); // Empieza con F porque anula Facturas
                        break;
                    case GUIA:
                        numeracion.setSerie("T001");
                }
                numeracion.setUltimoNumero(0);

                numeracionJpaRepository.save(numeracion);
                System.out.println("🔢 Numeración inicializada para: " + nombre + " (Serie: " + numeracion.getSerie() + ")");
            }
        }


        // Inicializar Tipos de Pago
        for (TipoPagoNombre nombre : TipoPagoNombre.values()) {

            Optional<TipoPagoJpaEntity> existe=tipoPagoJpaRepository.findByNombrePago(nombre);
            if (existe.isEmpty()) {
                TipoPagoJpaEntity nuevoPago =new TipoPagoJpaEntity(nombre);
                tipoPagoJpaRepository.save(nuevoPago);
                System.out.println("Configuración: Tipo de pago '" + nombre + "' inicializado.");
            }
        }


    }

}



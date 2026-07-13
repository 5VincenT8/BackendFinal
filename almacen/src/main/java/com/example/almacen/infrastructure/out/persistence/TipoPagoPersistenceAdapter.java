package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.TipoBoletaNombre;
import com.example.almacen.domain.model.TipoPago;
import com.example.almacen.domain.model.TipoPagoNombre;
import com.example.almacen.domain.port.out.TipoPagoPort;
import com.example.almacen.infrastructure.out.entity.TipoPagoJpaEntity;
import com.example.almacen.infrastructure.out.repository.TipoPagoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TipoPagoPersistenceAdapter implements TipoPagoPort {
    private final TipoPagoJpaRepository repository;

    public TipoPagoPersistenceAdapter(TipoPagoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<TipoPago> findByNombrePago(TipoPagoNombre nombrePago){
        return repository.findByNombrePago(nombrePago)
                .map(tipoPagoJpaEntity -> new TipoPago(
                        tipoPagoJpaEntity.getIdPago(),
                        tipoPagoJpaEntity.getNombrePago()
//                        TipoBoletaNombre.valueOf(tipoPagoJpaEntity.getNombrePago().name())
                ));
    }
}

package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.TipoBoleta;
import com.example.almacen.domain.model.TipoBoletaNombre;
import com.example.almacen.domain.port.out.TipoBoletaPort;
import com.example.almacen.infrastructure.out.entity.TipoBoletaJpaEntity;
import com.example.almacen.infrastructure.out.repository.TipoBoletaJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TipoBoletaPersistenceAdapter implements TipoBoletaPort {
    private final TipoBoletaJpaRepository repository;

    public TipoBoletaPersistenceAdapter(TipoBoletaJpaRepository repository) {
        this.repository = repository;
    }


    @Override
    public Optional<TipoBoleta> findById(Integer id) {
        return repository.findById(id)
                .map(entity -> new TipoBoleta(entity.getIdBoleta(), entity.getNombre()));
    }

    @Override
    public Optional<TipoBoleta> findByNombre(TipoBoletaNombre nombre) {
        return repository.findByNombre(nombre)
                .map(tipoBoletaJpaEntity -> new TipoBoleta(
                        tipoBoletaJpaEntity.getIdBoleta(),
                        tipoBoletaJpaEntity.getNombre()
                ));
    }
}
package com.example.almacen.infrastructure.out.persistence;

import com.example.almacen.domain.model.NumeracionComprobante;
import com.example.almacen.domain.model.TipoBoleta;
import com.example.almacen.domain.model.TipoBoletaNombre;
import com.example.almacen.domain.port.out.NumeracionPort;
import com.example.almacen.infrastructure.out.entity.NumeracionJpaEntity;
import com.example.almacen.infrastructure.out.repository.NumeracionJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class NumeracionPersistenceAdapter implements NumeracionPort {

    public final NumeracionJpaRepository repository;

    public NumeracionPersistenceAdapter(NumeracionJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<NumeracionComprobante> buscarPorTipoForUpdate(TipoBoletaNombre tipo) {
        return repository.findByTipoBoletaForUpdate(tipo)
                .map(entity -> new NumeracionComprobante(
                        entity.getId(),
                        new TipoBoleta(entity.getTipoBoleta()),
                        entity.getSerie(),
                        entity.getUltimoNumero()
                ));
    }

    @Override
    public Optional<NumeracionComprobante> buscarPorTipo(TipoBoletaNombre tipo) {
        return repository.findByTipoBoleta(tipo)
                .map(entity -> new NumeracionComprobante(
                        entity.getId(),
                        new TipoBoleta(entity.getTipoBoleta().ordinal(),entity.getTipoBoleta()),
                        entity.getSerie(),
                        entity.getUltimoNumero()
                ));
    }

    @Override
    public void actualizar(NumeracionComprobante numeracion){

            NumeracionJpaEntity entity = repository.findByTipoBoleta(numeracion.getIdTipoBoleta().getNombre())
                    .orElse(new NumeracionJpaEntity());

            entity.setTipoBoleta(numeracion.getIdTipoBoleta().getNombre());
            entity.setSerie(numeracion.getSerie());
            entity.setUltimoNumero(numeracion.getUltimoNumero());

            repository.save(entity);
    }
}

package com.example.almacen.domain.model;

public class TipoBoleta {

    private Integer idBoleta;
    private TipoBoletaNombre nombre;


    public TipoBoleta() {
    }

    public TipoBoleta(Integer idBoleta, TipoBoletaNombre nombre) {
        this.idBoleta = idBoleta;
        this.nombre = nombre;
    }

    public TipoBoleta(TipoBoletaNombre tipoBoleta) {
    }

    public Integer getIdBoleta() {
        return idBoleta;
    }

    public void setIdBoleta(Integer idBoleta) {
        this.idBoleta = idBoleta;
    }

    public TipoBoletaNombre getNombre() {
        return nombre;
    }

    public void setNombre(TipoBoletaNombre nombre) {
        this.nombre = nombre;
    }
}

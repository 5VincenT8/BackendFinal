package com.example.almacen.domain.model;

public class NumeracionComprobante {
    private Long id;
    private TipoBoleta idTipoBoleta; // Relación con tu clase TipoBoleta
    private String serie;        // "B001", "F001", "BC01, FC01"
    private Integer ultimoNumero; // El último correlativo generado

    public NumeracionComprobante() {
    }

    public NumeracionComprobante(Long  id, TipoBoleta idTipoBoleta, String serie, Integer ultimoNumero) {
        this.id = id;
        this.idTipoBoleta = idTipoBoleta;
        this.serie = serie;
        this.ultimoNumero = ultimoNumero;
    }


    public Long  getId() {
        return id;
    }

    public void setId(Long  id) {
        this.id = id;
    }

    public TipoBoleta getIdTipoBoleta() {
        return idTipoBoleta;
    }

    public void setIdTipoBoleta(TipoBoleta idTipoBoleta) {
        this.idTipoBoleta = idTipoBoleta;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Integer getUltimoNumero() {
        return ultimoNumero;
    }

    public void setUltimoNumero(Integer ultimoNumero) {
        this.ultimoNumero = ultimoNumero;
    }
}

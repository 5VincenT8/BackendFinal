package com.example.almacen.domain.model;

public class TipoPago {

    private Integer idPago;
    private TipoPagoNombre nombrePago;


    public TipoPago() {
    }

    public TipoPago(Integer idPago, TipoPagoNombre nombrePago) {
        this.idPago = idPago;
        this.nombrePago = nombrePago;
    }

    public Integer getIdPago() {
        return idPago;
    }

    public void setIdPago(Integer idPago) {
        this.idPago = idPago;
    }

    public  TipoPagoNombre getNombrePago() {
        return nombrePago;
    }

    public void setNombrePago( TipoPagoNombre nombrePago) {
        this.nombrePago = nombrePago;
    }
}

package com.example.almacen.domain.model;

public enum TipoNombreDocumentoIdentidad {
    DNI("1", 8),
    RUC("6", 11),
    CARNET_EXTRANJERIA("4", 9),
    PASAPORTE("7", 12);

    private final String codigoSunat;
    private final int longitudDefault;

    TipoNombreDocumentoIdentidad(String codigoSunat, int longitudDefault) {
        this.codigoSunat = codigoSunat;
        this.longitudDefault = longitudDefault;
    }

    public String getCodigoSunat() { return codigoSunat; }
    public int getLongitudDefault() { return longitudDefault; }
}

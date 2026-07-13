package com.example.almacen.infrastructure.out.entity;

import java.util.Objects;

public class LoteProductId {

    private Long idProduct;


    private Long idLote;

    public LoteProductId() {}


    public LoteProductId(Long idProduct, Long idLote) {
        this.idProduct = idProduct;
        this.idLote = idLote;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LoteProductId that = (LoteProductId) o;
        return Objects.equals(idProduct, that.idProduct) &&
                Objects.equals(idLote, that.idLote);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProduct, idLote);
    }

    public Long getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(Long idProduct) {
        this.idProduct = idProduct;
    }

    public Long getIdLote() {
        return idLote;
    }

    public void setIdLote(Long idLote) {
        this.idLote = idLote;
    }

}

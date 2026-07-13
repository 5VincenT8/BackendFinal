package com.example.almacen.infrastructure.out.entity;

import java.io.Serializable;
import java.util.Objects;

public class ventaDetalleId implements Serializable {
    private Long idVenta;

    private Long idProducto;

    public ventaDetalleId() {
    }

    public ventaDetalleId(Long idVenta, Long idProducto) {
        this.idVenta = idVenta;
        this.idProducto = idProducto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ventaDetalleId that = (ventaDetalleId) o;
        return Objects.equals(idVenta, that.idVenta) &&
                Objects.equals(idProducto, that.idProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idVenta, idProducto);
    }

    public Long getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Long idVenta) {
        this.idVenta = idVenta;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

}

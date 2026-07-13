package com.example.almacen.infrastructure.out.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="Categoria")
public class CategoriaJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Categoria")
    Long idCategoria;

    @Column(name="nombre_Categoria", nullable = false)
    String nombreCategoria;


    public CategoriaJpaEntity() {
    }

    public CategoriaJpaEntity(Long idCategoria, String nombreCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    @OneToMany(mappedBy = "categoria", fetch = FetchType.LAZY)
    private List<ProductJpaEntity> product;

}


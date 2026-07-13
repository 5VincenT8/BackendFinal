package com.example.almacen.infrastructure.out.entity;

import com.example.almacen.domain.model.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "Usuario_Role")
public class UsuarioRoleJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Integer idUsuario;

    @Column(name = "user_name")
    private String userName;


    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;


    public UsuarioRoleJpaEntity() {
    }

    public UsuarioRoleJpaEntity( String userName, String password, Role role) {

        this.userName = userName;
        this.password = password;
        this.role = role;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
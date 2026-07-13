package com.example.almacen.domain.model;

public class UsuarioRole {

    private Integer idUsuario;
    private String userName;
    private String password;
    private Role role;


    public UsuarioRole() {}

    public UsuarioRole(Integer idUsuario, String userName, String password, Role role) {
        this.idUsuario = idUsuario;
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

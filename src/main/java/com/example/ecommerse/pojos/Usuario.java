package com.example.ecommerse.pojos;

public class Usuario extends Persona {
    private Integer id_usuario;
    private String contrasena;
    private Rol rol;

    public Usuario(String nombre, String correo, String contrasena, Integer activo, Rol rol) {
        super(nombre, correo, activo);
        this.id_usuario = null;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public Usuario(Integer id_usuario, String nombre, String correo, String contrasena, Integer activo, Rol rol) {
        super(nombre, correo, activo);
        this.id_usuario = id_usuario;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public Integer getId_usuario() { return id_usuario; }
    public void setId_usuario(Integer id_usuario) { this.id_usuario = id_usuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
}

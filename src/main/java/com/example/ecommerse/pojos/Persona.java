package com.example.ecommerse.pojos;

public abstract class Persona {
    protected String nombre;
    protected String correo;
    protected Integer activo;

    public Persona(String nombre, String correo, Integer activo) {
        this.nombre = nombre;
        this.correo = correo;
        this.activo = activo;
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }

    public void setCorreo(String correo) { this.correo = correo; }

    public Integer getActivo() { return activo; }

    public void setActivo(Integer activo) { this.activo = activo; }
}

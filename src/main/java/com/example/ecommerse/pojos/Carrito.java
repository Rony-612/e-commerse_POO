package com.example.ecommerse.pojos;

import java.time.LocalDateTime;

public class Carrito {
    private Integer id_carrito;
    private Usuario usuario;
    private LocalDateTime creado_en;


    public Carrito(Usuario usuario, LocalDateTime creado_en) {
        this.id_carrito = null;
        this.usuario = usuario;
        this.creado_en = creado_en;

    }

    public Carrito(Integer id_carrito, Usuario usuario, LocalDateTime creado_en) {
        this.id_carrito = id_carrito;
        this.usuario = usuario;
        this.creado_en = creado_en;
    }

    public Integer getId_carrito() {
        return id_carrito;
    }

    public void setId_carrito(Integer id_carrito) {
        this.id_carrito = id_carrito;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getCreado_en() {
        return creado_en;
    }

    public void setCreado_en(LocalDateTime creado_en) {
        this.creado_en = creado_en;
    }

}

package com.example.ecommerse.pojos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;

public class Pedido {
    private Integer id_pedido;
    private Usuario usuario;
    private LocalDateTime fecha_pedido;
    private String estado;
    private Double total;

    public Pedido(Usuario usuario, LocalDateTime fecha_pedido, String estado, Double total) {
        this.id_pedido = null;
        this.usuario = usuario;
        this.fecha_pedido = fecha_pedido;
        this.estado = estado;
        this.total = total;
    }

    public Pedido(Integer id_pedido, Usuario usuario, LocalDateTime fecha_pedido, String estado, Double total) {
        this.id_pedido = id_pedido;
        this.usuario = usuario;
        this.fecha_pedido = fecha_pedido;
        this.estado = estado;
        this.total = total;
    }

    public Integer getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Integer id_pedido) {
        this.id_pedido = id_pedido;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getFecha_pedido() {
        return fecha_pedido;
    }

    public void setFecha_pedido(LocalDateTime fecha_pedido) {
        this.fecha_pedido = fecha_pedido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

}

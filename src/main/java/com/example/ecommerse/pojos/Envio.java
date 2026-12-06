package com.example.ecommerse.pojos;

import java.time.LocalDateTime;

public class Envio {
    private Integer id_envio;
    private Pedido pedido;
    private Direccion direccion;
    private String guia;
    private LocalDateTime fecha_envio;
    private LocalDateTime fecha_entrega;
    private String transportista;

    public Envio(Pedido pedido, Direccion direccion, String guia, LocalDateTime fecha_envio, LocalDateTime fecha_entrega, String transportista) {
        this.id_envio = null;
        this.pedido = pedido;
        this.direccion = direccion;
        this.guia = guia;
        this.fecha_envio = fecha_envio;
        this.fecha_entrega = fecha_entrega;
        this.transportista = transportista;
    }

    public Envio(Integer id_envio, Pedido pedido, Direccion direccion, String guia, LocalDateTime fecha_envio, LocalDateTime fecha_entrega, String transportista) {
        this.id_envio = id_envio;
        this.pedido = pedido;
        this.direccion = direccion;
        this.guia = guia;
        this.fecha_envio = fecha_envio;
        this.fecha_entrega = fecha_entrega;
        this.transportista = transportista;
    }

    public Integer getId_envio() {
        return id_envio;
    }

    public void setId_envio(Integer id_envio) {
        this.id_envio = id_envio;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public Integer getId_pedido() {
        return pedido.getId_pedido();
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public Integer getId_direccion() {
        return direccion.getId_direccion();
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public String getGuia() {
        return guia;
    }

    public void setGuia(String guia) {
        this.guia = guia;
    }

    public LocalDateTime getFecha_envio() {
        return fecha_envio;
    }

    public void setFecha_envio(LocalDateTime fecha_envio) {
        this.fecha_envio = fecha_envio;
    }

    public LocalDateTime getFecha_entrega() {
        return fecha_entrega;
    }

    public void setFecha_entrega(LocalDateTime fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    public String getTransportista() {
        return transportista;
    }

    public void setTransportista(String transportista) {
        this.transportista = transportista;
    }
}

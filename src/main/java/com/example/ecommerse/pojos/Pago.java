package com.example.ecommerse.pojos;

import java.time.LocalDateTime;

public class Pago {
    private Integer id_pago;
    private Pedido pedido;
    private String metodo;
    private Double monto;
    private LocalDateTime fecha_pago;
    private String estado;
    private String referencia;

    public Pago(Pedido pedido, String metodo, Double monto, LocalDateTime fecha_pago, String estado, String referencia) {
        this.id_pago = null;
        this.pedido = pedido;
        this.metodo = metodo;
        this.monto = monto;
        this.fecha_pago = fecha_pago;
        this.estado = estado;
        this.referencia = referencia;
    }

    public Pago(Integer id_pago, Pedido pedido, String metodo, Double monto, LocalDateTime fecha_pago, String estado, String referencia) {
        this.id_pago = id_pago;
        this.pedido = pedido;
        this.metodo = metodo;
        this.monto = monto;
        this.fecha_pago = fecha_pago;
        this.estado = estado;
        this.referencia = referencia;
    }

    public Integer getId_pago() {
        return id_pago;
    }

    public void setId_pago(Integer id_pago) {
        this.id_pago = id_pago;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public LocalDateTime getFecha_pago() {
        return fecha_pago;
    }

    public void setFecha_pago(LocalDateTime fecha_pago) {
        this.fecha_pago = fecha_pago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
}

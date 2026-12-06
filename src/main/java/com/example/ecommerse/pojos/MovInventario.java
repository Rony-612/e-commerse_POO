package com.example.ecommerse.pojos;

import java.time.LocalDateTime;

public class MovInventario {
    private Integer id_movimiento;
    private Producto producto;
    private String tipo;
    private Integer cantidad;
    private LocalDateTime fecha_movimiento;
    private String referencia;

    public MovInventario(Producto producto, String tipo, Integer cantidad, LocalDateTime fecha_movimiento, String referencia) {
        this.id_movimiento = null;
        this.producto = producto;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha_movimiento = fecha_movimiento;
        this.referencia = referencia;
    }

    public MovInventario(Integer id_movimiento, Producto producto, String tipo, Integer cantidad, LocalDateTime fecha_movimiento, String referencia) {
        this.id_movimiento = id_movimiento;
        this.producto = producto;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha_movimiento = fecha_movimiento;
        this.referencia = referencia;
    }

    public Integer getId_movimiento() {
        return id_movimiento;
    }

    public void setId_movimiento(Integer id_movimiento) {
        this.id_movimiento = id_movimiento;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getFecha_movimiento() {
        return fecha_movimiento;
    }

    public void setFecha_movimiento(LocalDateTime fecha_movimiento) {
        this.fecha_movimiento = fecha_movimiento;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
}

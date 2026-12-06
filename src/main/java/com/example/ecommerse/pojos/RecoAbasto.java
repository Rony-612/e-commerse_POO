package com.example.ecommerse.pojos;

import java.time.LocalDateTime;

public class RecoAbasto {
    private Integer id_recomendacion;
    private Producto producto;
    private LocalDateTime fecha_recomendacion;
    private Integer stock_actual;
    private Integer demanda_esperada;
    private Integer cantidad_sugerida;
    private String motivo;
    private Integer atendida;

    public RecoAbasto(Producto producto, LocalDateTime fecha_recomendacion, Integer stock_actual, Integer demanda_esperada, Integer cantidad_sugerida, String motivo, Integer atendida) {
        this.id_recomendacion = null;
        this.producto = producto;
        this.fecha_recomendacion = fecha_recomendacion;
        this.stock_actual = stock_actual;
        this.demanda_esperada = demanda_esperada;
        this.cantidad_sugerida = cantidad_sugerida;
        this.motivo = motivo;
        this.atendida = atendida;
    }

    public RecoAbasto(Integer id_recomendacion, Producto producto, LocalDateTime fecha_recomendacion, Integer stock_actual, Integer demanda_esperada, Integer cantidad_sugerida, String motivo, Integer atendida) {
        this.id_recomendacion = id_recomendacion;
        this.producto = producto;
        this.fecha_recomendacion = fecha_recomendacion;
        this.stock_actual = stock_actual;
        this.demanda_esperada = demanda_esperada;
        this.cantidad_sugerida = cantidad_sugerida;
        this.motivo = motivo;
        this.atendida = atendida;
    }

    public Integer getId_recomendacion() {
        return id_recomendacion;
    }

    public void setId_recomendacion(Integer id_recomendacion) {
        this.id_recomendacion = id_recomendacion;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public LocalDateTime getFecha_recomendacion() {
        return fecha_recomendacion;
    }

    public void setFecha_recomendacion(LocalDateTime fecha_recomendacion) {
        this.fecha_recomendacion = fecha_recomendacion;
    }

    public Integer getStock_actual() {
        return stock_actual;
    }

    public void setStock_actual(Integer stock_actual) {
        this.stock_actual = stock_actual;
    }

    public Integer getDemanda_esperada() {
        return demanda_esperada;
    }

    public void setDemanda_esperada(Integer demanda_esperada) {
        this.demanda_esperada = demanda_esperada;
    }

    public Integer getCantidad_sugerida() {
        return cantidad_sugerida;
    }

    public void setCantidad_sugerida(Integer cantidad_sugerida) {
        this.cantidad_sugerida = cantidad_sugerida;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Integer getAtendida() {
        return atendida;
    }

    public void setAtendida(Integer atendida) {
        this.atendida = atendida;
    }
}

package com.example.ecommerse.pojos;

import java.time.LocalDateTime;
import java.util.LinkedList;

public class Compra {
    private Integer id_compra;
    private Proveedor proveedor;
    private LocalDateTime fecha_compra;
    private String estado;
    private Double total;

    public Compra(Proveedor proveedor, LocalDateTime fecha_compra, String estado, Double total) {
        this.id_compra = null;
        this.proveedor = proveedor;
        this.fecha_compra = fecha_compra;
        this.estado = estado;
        this.total = total;
    }

    public Compra(Integer id_compra, Proveedor proveedor, LocalDateTime fecha_compra, String estado, Double total) {
        this.id_compra = id_compra;
        this.proveedor = proveedor;
        this.fecha_compra = fecha_compra;
        this.estado = estado;
        this.total = total;
    }

    public Integer getId_compra() {
        return id_compra;
    }

    public void setId_compra(Integer id_compra) {
        this.id_compra = id_compra;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public LocalDateTime getFecha_compra() {
        return fecha_compra;
    }

    public void setFecha_compra(LocalDateTime fecha_compra) {
        this.fecha_compra = fecha_compra;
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

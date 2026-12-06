package com.example.ecommerse.pojos;

public class DetCompra {
    private Integer id_detalle_compra;
    private Compra compra;
    private Producto producto;
    private Integer cantidad;
    private Double costo_unitario;

    public DetCompra(Compra compra, Producto producto, Integer cantidad, Double costo_unitario) {
        this.id_detalle_compra = null;
        this.compra = compra;
        this.producto = producto;
        this.cantidad = cantidad;
        this.costo_unitario = costo_unitario;
    }

    public DetCompra(Integer id_detalle_compra, Compra compra, Producto producto, Integer cantidad, Double costo_unitario) {
        this.id_detalle_compra = id_detalle_compra;
        this.compra = compra;
        this.producto = producto;
        this.cantidad = cantidad;
        this.costo_unitario = costo_unitario;
    }

    public Integer getId_detalle_compra() {
        return id_detalle_compra;
    }

    public void setId_detalle_compra(Integer id_detalle_compra) {
        this.id_detalle_compra = id_detalle_compra;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getCosto_unitario() {
        return costo_unitario;
    }

    public void setCosto_unitario(Double costo_unitario) {
        this.costo_unitario = costo_unitario;
    }
}

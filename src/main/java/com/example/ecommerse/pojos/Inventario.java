package com.example.ecommerse.pojos;

public class Inventario {
    private Integer id_inventario;
    private Producto producto;
    private Integer stock_actual;
    private Integer stock_minimo;
    private Integer punto_reorden;

    public Inventario(Producto producto, Integer stock_actual, Integer stock_minimo, Integer punto_reorden) {
        this.id_inventario = null;
        this.producto = producto;
        this.stock_actual = stock_actual;
        this.stock_minimo = stock_minimo;
        this.punto_reorden = punto_reorden;
    }

    public Inventario(Integer id_inventario, Producto producto, Integer stock_actual, Integer stock_minimo, Integer punto_reorden) {
        this.id_inventario = id_inventario;
        this.producto = producto;
        this.stock_actual = stock_actual;
        this.stock_minimo = stock_minimo;
        this.punto_reorden = punto_reorden;
    }

    public Integer getId_inventario() {
        return id_inventario;
    }

    public void setId_inventario(Integer id_inventario) {
        this.id_inventario = id_inventario;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getStock_actual() {
        return stock_actual;
    }

    public void setStock_actual(Integer stock_actual) {
        this.stock_actual = stock_actual;
    }

    public Integer getStock_minimo() {
        return stock_minimo;
    }

    public void setStock_minimo(Integer stock_minimo) {
        this.stock_minimo = stock_minimo;
    }

    public Integer getPunto_reorden() {
        return punto_reorden;
    }

    public void setPunto_reorden(Integer punto_reorden) {
        this.punto_reorden = punto_reorden;
    }
}

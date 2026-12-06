package com.example.ecommerse.pojos;

public class Producto {
    private Integer id_producto;
    private String nombre;
    private String descripcion;
    private String sku;
    private Categoria categoria;
    private Double precio_unitario;
    private Integer activo;

    public Producto(String nombre, String descripcion, String sku, Categoria categoria, Double precio_unitario, Integer activo) {
        this.id_producto = null;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.sku = sku;
        this.categoria = categoria;
        this.precio_unitario = precio_unitario;
        this.activo = activo;
    }

    public Producto(Integer id_producto, String nombre, String descripcion, String sku, Categoria categoria, Double precio_unitario, Integer activo) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.sku = sku;
        this.categoria = categoria;
        this.precio_unitario = precio_unitario;
        this.activo = activo;
    }

    public Integer getId_producto() {
        return id_producto;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(Double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public Integer getActivo() {
        return activo;
    }

    public void setActivo(Integer activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return this.getNombre();
    }
}

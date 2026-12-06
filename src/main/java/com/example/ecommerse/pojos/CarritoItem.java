package com.example.ecommerse.pojos;

public class CarritoItem {
    private Integer id_item_carrito;
    private Carrito carrito;
    private Producto producto;
    private Integer cantidad;
    private Double precio_unitario;

    public CarritoItem(Carrito carrito, Producto producto, Integer cantidad, Double precio_unitario) {
        this.id_item_carrito = null;
        this.carrito = carrito;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
    }

    public CarritoItem(Integer id_item_carrito, Carrito carrito, Producto producto, Integer cantidad, Double precio_unitario) {
        this.id_item_carrito = id_item_carrito;
        this.carrito = carrito;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
    }

    public Integer getId_item_carrito() {
        return id_item_carrito;
    }

    public void setId_item_carrito(Integer id_item_carrito) {
        this.id_item_carrito = id_item_carrito;
    }

    public Carrito getCarrito() {
        return carrito;
    }

    public void setCarrito(Carrito carrito) {
        this.carrito = carrito;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public String getNombre_producto() {
        return producto.getNombre();
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(Double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }
}

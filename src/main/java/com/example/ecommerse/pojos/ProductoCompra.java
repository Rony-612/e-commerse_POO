package com.example.ecommerse.pojos;

public class ProductoCompra {
    private Producto producto;
    private Integer cantidad;

    public ProductoCompra(Producto producto) {
        this.producto = producto;
        this.cantidad = 1;
    }

    public Producto getProducto() {
        return producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return producto.getNombre();
    }

    public String getDescripcion() {
        return producto.getDescripcion();
    }

    public String getSku() {
        return producto.getSku();
    }

    public String getCategoria() {
        return producto.getCategoria().getNombre();
    }

    public Double getPrecio_unitario() {
        return producto.getPrecio_unitario();
    }
}

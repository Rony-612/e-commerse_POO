package com.example.ecommerse.pojos;

public class DetPedido {
    private Integer id_detalle_pedido;
    private Pedido pedido;
    private Producto producto;
    private Integer cantidad;
    private Double precio_unitario;

    public DetPedido(Pedido pedido, Producto producto, Integer cantidad, Double precio_unitario) {
        this.id_detalle_pedido = null;
        this.pedido = pedido;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
    }

    public DetPedido(Integer id_detalle_pedido, Pedido pedido, Producto producto, Integer cantidad, Double precio_unitario) {
        this.id_detalle_pedido = id_detalle_pedido;
        this.pedido = pedido;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
    }

    public Integer getId_detalle_pedido() {
        return id_detalle_pedido;
    }

    public void setId_detalle_pedido(Integer id_detalle_pedido) {
        this.id_detalle_pedido = id_detalle_pedido;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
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

    public Double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(Double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }
}

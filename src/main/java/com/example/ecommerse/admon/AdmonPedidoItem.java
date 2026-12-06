package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.DetPedido;
import com.example.ecommerse.pojos.Pedido;
import com.example.ecommerse.pojos.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonPedidoItem {
    private BD conexion = BD.getBd();
    private AdmonProducto admonProducto = new AdmonProducto();
    private Logger logger = LoggerFactory.getLogger(AdmonPedidoItem.class);

    public LinkedList<DetPedido> obtenerItemsPorPedido(Pedido pedido) {
        LinkedList<DetPedido> items = new LinkedList<>();
        try {
            String sql = String.format("SELECT id_detalle_pedido, id_pedido, id_producto, cantidad, precio_unitario FROM detalle_pedido WHERE id_pedido = %d", pedido.getId_pedido());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Producto producto = admonProducto.obtenerProductoPorId(rs.getInt("id_producto"));
                DetPedido item = new DetPedido(rs.getInt("id_detalle_pedido"), pedido, producto, rs.getInt("cantidad"), rs.getDouble("precio_unitario"));
                items.add(item);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener items del pedido {}", pedido.getId_pedido(), ex);
        }
        return items;
    }

    public boolean agregarItemPedido(DetPedido detPedido) {
        try {
            String sql = String.format("INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, precio_unitario ) VALUES (%d, %d, %d,%f)",detPedido.getPedido().getId_pedido(),detPedido.getProducto().getId_producto(),detPedido.getCantidad(),detPedido.getPrecio_unitario());
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al agregar item al pedido {}", detPedido.getPedido().getId_pedido(), ex);
            return false;
        }
    }
}

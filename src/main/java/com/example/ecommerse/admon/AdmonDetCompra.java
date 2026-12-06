package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Compra;
import com.example.ecommerse.pojos.DetCompra;
import com.example.ecommerse.pojos.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonDetCompra {
    private BD conexion= BD.getBd();
    private AdmonProducto admonProducto=new AdmonProducto();
    private Logger logger = LoggerFactory.getLogger(AdmonDetCompra.class);


    public boolean agregarDetalle(DetCompra det) {
        try {
            String sql = String.format("INSERT INTO detalle_compra (id_compra, id_producto, cantidad, costo_unitario) VALUES (%d, %d, %d, %f)", det.getCompra().getId_compra(), det.getProducto().getId_producto(), det.getCantidad(), det.getCosto_unitario());
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al agregar detalle de compra para compra=" + det.getCompra().getId_compra(), ex);
            return false;
        }
    }

    public LinkedList<DetCompra> obtenerDetallesPorCompra(Compra compra) {
        LinkedList<DetCompra> detalles = new LinkedList<>();
        try {
            String sql = String.format("SELECT * FROM detalle_compra WHERE id_compra=%d", compra.getId_compra());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Producto producto = admonProducto.obtenerProductoPorId(rs.getInt("id_producto"));
                DetCompra det = new DetCompra(rs.getInt("id_detalle_compra"),compra, producto, rs.getInt("cantidad"), rs.getDouble("costo_unitario"));
                detalles.add(det);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener detalles de compra {}", compra.getId_compra(), ex);
        }
        return detalles;
    }
}


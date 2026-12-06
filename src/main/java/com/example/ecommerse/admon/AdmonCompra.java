package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class AdmonCompra {
    private BD conexion= BD.getBd();
    private AdmonProveedor admonProveedor=new AdmonProveedor();
    private AdmonDetCompra admonDetCompra=new AdmonDetCompra();
    private AdmonInventario admonInventario=new AdmonInventario();
    private AdmonMovInventario admonMovInventario=new AdmonMovInventario();
    private Logger logger = LoggerFactory.getLogger(AdmonCompra.class);


    public LinkedList<Compra> obtenerCompras() {
        LinkedList<Compra> compras = new LinkedList<>();
        try {
            String sql = "SELECT * FROM compras";
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                LocalDateTime fechaCompra=convertirFechaEnvio(rs.getString("fecha_compra"));
                Proveedor proveedor = admonProveedor.obtenerProveedorPorId(rs.getInt("id_proveedor"));
                Compra compra = new Compra(rs.getInt("id_compra"), proveedor, fechaCompra, rs.getString("estado"),rs.getDouble("total"));
                compras.add(compra);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener compras", ex);
        }
        return compras;
    }

    public Compra obtenerCompra(Compra compra) {
        try{
            String sql = String.format("SELECT * FROM compras WHERE id_proveedor=%d AND fecha_compra='%s'", compra.getProveedor().getId_proveedor(),compra.getFecha_compra());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                LocalDateTime fecha=convertirFechaEnvio(rs.getString("fecha_compra"));
                Proveedor proveedor = admonProveedor.obtenerProveedorPorId(rs.getInt("id_proveedor"));
                return new Compra(rs.getInt("id_compra"), proveedor, fecha, rs.getString("estado"),rs.getDouble("total"));
            }
            return null;
        }catch(Exception ex){
            logger.error("Error al obtener compra", ex);
            return null;
        }
    }

    public boolean agregarCompra(Compra compra) {
        try {
            String sql = String.format("INSERT INTO compras (id_proveedor,fecha_compra,estado,total) VALUES (%d,'%s','%s',%f)",compra.getProveedor().getId_proveedor(),compra.getFecha_compra(),compra.getEstado(),compra.getTotal());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar compra", ex);
            return false;
        }
    }

    public boolean editarEstadoCompra(String estado, Integer idCompra) {
        try {
            String sql = String.format("UPDATE compras SET estado='%s' WHERE id_compra=%d", estado, idCompra);
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al editar estado de compra", ex);
            return false;
        }
    }

    public boolean recibirCompra(Compra compra) {
        try {
            LinkedList<DetCompra> detalles = admonDetCompra.obtenerDetallesPorCompra(compra);
            for (DetCompra det : detalles) {
                Inventario inv = admonInventario.obtenerInventarioPorProducto(det.getProducto().getId_producto());
                admonInventario.aumentarStock(det.getProducto().getId_producto(), det.getCantidad());
                LocalDateTime fecha = LocalDateTime.now();
                admonMovInventario.agregarMovimiento(det.getProducto().getId_producto(), "ENTRADA", det.getCantidad(), fecha, String.format("Compra proveedor #%d", compra.getId_compra()));
            }
            return editarEstadoCompra("RECIBIDA", compra.getId_compra());
        } catch (Exception ex) {
            logger.error("Error al recibir compra {}", compra.getId_compra(), ex);
            return false;
        }
    }


    public boolean cancelarCompra(Integer idCompra) {
        return editarEstadoCompra("CANCELADA", idCompra);
    }

    public LocalDateTime convertirFechaEnvio(String fecha) {
        LocalDateTime fechaEntrega = null;
        if(fecha!=null && !fecha.equals("NULL")) {
            return LocalDateTime.parse(fecha);
        }
        return fechaEntrega;
    }
}

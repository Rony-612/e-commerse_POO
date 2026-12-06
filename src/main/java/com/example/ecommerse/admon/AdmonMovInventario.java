package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Inventario;
import com.example.ecommerse.pojos.MovInventario;
import com.example.ecommerse.pojos.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class AdmonMovInventario {
    private BD conexion=BD.getBd();
    private AdmonProducto admonProducto=new AdmonProducto();
    private Logger logger = LoggerFactory.getLogger(AdmonMovInventario.class);

    public LinkedList<MovInventario> obtenerMovimientos(Inventario inventario){
        LinkedList<MovInventario> movimientos = new LinkedList<>();
        try{
            String sql = String.format("SELECT * FROM inventario_movimientos WHERE id_producto=%d",inventario.getProducto().getId_producto());
            ResultSet rs = conexion.ejecutarConsulta(sql);

            while (rs != null && rs.next()) {
                Producto producto=admonProducto.obtenerProductoPorId(rs.getInt("id_producto"));
                LocalDateTime fecha=convertirFechaEnvio(rs.getString("fecha_movimiento"));
                MovInventario movimiento = new MovInventario(rs.getInt("id_movimiento"),producto,rs.getString("tipo"),rs.getInt("cantidad"),fecha,rs.getString("referencia"));
                movimientos.add(movimiento);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener movimientos de inventario", ex);
        }
        return movimientos;
    }

    public boolean agregarMovimiento(Integer idProducto, String tipo, Integer cantidad,LocalDateTime fecha, String referencia){
        try{
            String sql = String.format("INSERT INTO inventario_movimientos (id_producto, tipo, cantidad, fecha_movimiento, referencia) VALUES (%d,'%s',%d,'%s','%s')", idProducto, tipo, cantidad, fecha, referencia);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar movimiento de inventario", ex);
            return false;
        }
    }

    public LocalDateTime convertirFechaEnvio(String fecha) {
        LocalDateTime fechaEntrega = null;
        if(fecha!=null && !fecha.equals("NULL")) {
            return LocalDateTime.parse(fecha);
        }
        return fechaEntrega;
    }
}

package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Pedido;
import com.example.ecommerse.pojos.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class AdmonPedido {
    private BD conexion = BD.getBd();
    private AdmonUsuario admonUsuario=new AdmonUsuario();
    private Logger logger = LoggerFactory.getLogger(AdmonPedido.class);

    public LinkedList<Pedido> obtenerPedidosPorUsuario(Usuario usuario) {
        LinkedList<Pedido> pedidos = new LinkedList<>();
        try {
            String sql = String.format("SELECT id_pedido, id_usuario, fecha_pedido, estado, total FROM pedidos WHERE id_usuario = %d", usuario.getId_usuario());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                String fechaStr=rs.getString("fecha_pedido");
                LocalDateTime fecha = LocalDateTime.parse(fechaStr);
                Pedido pedido = new Pedido(rs.getInt("id_pedido"), usuario, fecha, rs.getString("estado"), rs.getDouble("total"));
                pedidos.add(pedido);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener pedidos para usuario {}", usuario.getId_usuario(), ex);
        }
        return pedidos;
    }

    public Pedido obtenerIDPedido(Usuario usuario,LocalDateTime fechaPedido) {
        try{
            String sql = String.format("SELECT * FROM pedidos WHERE id_usuario = %d AND fecha_pedido = '%s'", usuario.getId_usuario(), fechaPedido);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if(rs!=null && rs.next()){
                return new Pedido(rs.getInt("id_pedido"), usuario, fechaPedido, rs.getString("estado"), rs.getDouble("total"));
            }
            return null;
        }catch (Exception ex){
            logger.error("Error al buscar el pedido por usuario y fecha", ex);
            return null;
        }
    }

    public Pedido obtenerPedidoPorId(Integer id) {
        Pedido pedido = null;
        try{
            String sql = String.format("SELECT id_pedido, id_usuario, fecha_pedido, estado, total FROM pedidos WHERE id_pedido = %d", id);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                String fechaStr=rs.getString("fecha_pedido");
                LocalDateTime fecha = LocalDateTime.parse(fechaStr);
                Usuario usuario = admonUsuario.obtenerUsuarioPorId(rs.getInt("id_usuario"));
                pedido = new Pedido(rs.getInt("id_pedido"), usuario, fecha, rs.getString("estado"), rs.getDouble("total"));
            }
        }catch(Exception ex){
            logger.error("Error al obtener pedido por ID {}", id, ex);
        }
        return pedido;
    }

    public boolean agregarPedido(Pedido pedido) {
        try {
            String sql = String.format("INSERT INTO pedidos (id_usuario, fecha_pedido, estado, total) VALUES (%d,'%s','%s',%f)",pedido.getUsuario().getId_usuario(),pedido.getFecha_pedido(),pedido.getEstado(),pedido.getTotal());
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al agregar pedido", ex);
            return false;
        }
    }

    public boolean editarEstadoPedido(String estado, Pedido pedido) {
        try{
            String sql=String.format("UPDATE pedidos set estado='%s' WHERE id_pedido=%d",estado,pedido.getId_pedido());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al editar estado de pedido", ex);
            return false;
        }
    }

    public boolean eliminarPedido(Pedido pedido) {
        try{
            String sql= String.format("DELETE FROM pedidos WHERE id_pedido = %d", pedido.getId_pedido());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar pedido", ex);
            return false;
        }
    }
}

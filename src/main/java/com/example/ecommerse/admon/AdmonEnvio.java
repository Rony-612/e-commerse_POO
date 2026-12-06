package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Envio;
import com.example.ecommerse.pojos.Pedido;
import com.example.ecommerse.pojos.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class AdmonEnvio {
    private BD conexion=BD.getBd();
    private AdmonPedido admonPedido=new AdmonPedido();
    private AdmonDireccion admonDireccion=new AdmonDireccion();
    private Logger logger = LoggerFactory.getLogger(AdmonEnvio.class);

    public LinkedList<Envio> obtenerEnviosPorUsuario(Usuario usuario) {
        LinkedList<Pedido> pedidos= admonPedido.obtenerPedidosPorUsuario(usuario);
        LinkedList<Envio>envios=new LinkedList<>();
        try{
            for(Pedido pedido:pedidos){
                String sql = String.format("SELECT * FROM envios WHERE id_pedido = %d", pedido.getId_pedido());
                ResultSet rs = conexion.ejecutarConsulta(sql);
                if (rs != null && rs.next()){
                    LocalDateTime fechaEnvio=convertirFechaEnvio(rs.getString("fecha_envio"));
                    LocalDateTime fechaEntrega=convertirFechaEnvio(rs.getString("fecha_entrega"));
                    Envio envio=new Envio(rs.getInt("id_envio"),admonPedido.obtenerPedidoPorId(rs.getInt("id_pedido")),admonDireccion.obtenerDireccionPorId(rs.getInt("id_direccion")),rs.getString("guia"),fechaEnvio,fechaEntrega,rs.getString("transportista"));
                    envios.add(envio);
                }
            }
        }catch(Exception ex){
            logger.error("Error al consultar envíos del usuario {}", usuario.getId_usuario(), ex);
        }
        return envios;
    }

    public LinkedList<Envio> obtenerEnvios() {
        LinkedList<Envio>envios=new LinkedList<>();
        try{
            String sql = String.format("SELECT * FROM envios");
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while(rs != null && rs.next()){
                if(rs.getString("fecha_envio")!=null){
                    LocalDateTime fechaEnvio=convertirFechaEnvio(rs.getString("fecha_envio"));
                    if(rs.getString("fecha_entrega")!=null){
                        LocalDateTime fechaEntrega=convertirFechaEnvio(rs.getString("fecha_entrega"));
                        Envio envio=new Envio(rs.getInt("id_envio"),admonPedido.obtenerPedidoPorId(rs.getInt("id_pedido")),admonDireccion.obtenerDireccionPorId(rs.getInt("id_direccion")),rs.getString("guia"),fechaEnvio,fechaEntrega,rs.getString("transportista"));
                        envios.add(envio);
                    }else {
                        Envio envio = new Envio(rs.getInt("id_envio"), admonPedido.obtenerPedidoPorId(rs.getInt("id_pedido")), admonDireccion.obtenerDireccionPorId(rs.getInt("id_direccion")), rs.getString("guia"), fechaEnvio, null, rs.getString("transportista"));
                        envios.add(envio);
                    }
                }else {
                    Envio envio = new Envio(rs.getInt("id_envio"), admonPedido.obtenerPedidoPorId(rs.getInt("id_pedido")), admonDireccion.obtenerDireccionPorId(rs.getInt("id_direccion")), rs.getString("guia"), null,null, rs.getString("transportista"));
                    envios.add(envio);
                }
            }
        }catch(Exception ex){
            logger.error("Error al consultar todos los envíos", ex);
        }
        return envios;
    }

    public boolean agregarEnvio(Envio envio){
        try{
            String sql = String.format("INSERT INTO envios (id_pedido, id_direccion, guia, fecha_envio, fecha_entrega, transportista) VALUES (%d, %d, '%s', NULL, NULL, '%s')", envio.getPedido().getId_pedido(), envio.getDireccion().getId_direccion(), envio.getGuia(), envio.getTransportista());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar envío para pedido {}", envio.getPedido().getId_pedido(), ex);
            return false;
        }
    }

    public boolean editarFechaEnvio(int idEnvio, LocalDateTime fecha) {
        try {
            String sql = String.format("UPDATE envios SET fecha_envio = '%s' WHERE id_envio = %d", fecha, idEnvio);
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al actualizar fecha_envio para {}", idEnvio, ex);
            return false;
        }
    }

    public boolean editarFechaEntrega(int idEnvio, LocalDateTime fecha) {
        try {
            String sql = String.format("UPDATE envios SET fecha_entrega = '%s' WHERE id_envio = %d", fecha, idEnvio);
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al actualizar fecha_entrega para {}", idEnvio, ex);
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

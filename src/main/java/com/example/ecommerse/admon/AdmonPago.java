package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Pago;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.time.LocalDateTime;

public class AdmonPago {
    private BD conexion=BD.getBd();
    private Logger logger = LoggerFactory.getLogger(AdmonPago.class);


    public Integer obtenerIdPago(Integer id_pedido, LocalDateTime fecha){
        try{
            String sql = String.format("SELECT * FROM pagos WHERE id_pedido = %d AND fecha_pago = '%s'", id_pedido,fecha);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if(rs!=null && rs.next()){
                return rs.getInt("id_pago");
            }
            return null;
        }catch (Exception ex){
            logger.error("Error al obtener id de pago", ex);
            return null;
        }
    }

    public boolean agregarPago(Pago pago){
        try{
            String sql = String.format("INSERT INTO pagos (id_pedido, metodo, monto, fecha_pago, estado, referencia) VALUES (%d,'%s',%f,'%s','%s','%s')",pago.getPedido().getId_pedido(),pago.getMetodo(),pago.getMonto(),pago.getFecha_pago(),pago.getEstado(),pago.getReferencia());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar pago", ex);
            return false;
        }
    }

    public boolean editarEstadoPago(String estado,Integer id_pago){
        try{
            String sql=String.format("UPDATE pagos set estado='%s' WHERE id_pago=%d",estado,id_pago);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al actualizar estado de pago", ex);
            return false;
        }
    }

    public boolean eliminarPago(Pago pago){
        try{
            String sql = String.format("DELETE FROM pagos WHERE id_pedido=%d",pago.getPedido().getId_pedido());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar pago", ex);
            return false;
        }
    }
}

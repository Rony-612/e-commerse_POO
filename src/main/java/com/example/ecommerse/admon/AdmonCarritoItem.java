package com.example.ecommerse.admon;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.CarritoItem;
import com.example.ecommerse.pojos.Usuario;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonCarritoItem {
    private BD conexion=BD.getBd();
    private AdmonCarrito admonCarrito=new AdmonCarrito();
    private AdmonProducto admonProducto=new AdmonProducto();
    private Logger logger = LoggerFactory.getLogger(AdmonCarritoItem.class);

    public LinkedList<CarritoItem> obtenerItemsCarrito(Usuario usuario){
        Integer idCarrito= admonCarrito.obtenerCarritoActivo(usuario);
        LinkedList<CarritoItem> items = new LinkedList<>();
        try{
            String sql = String.format("SELECT * FROM carrito_items WHERE id_carrito = %d", idCarrito);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                CarritoItem item = new CarritoItem(rs.getInt("id_item_carrito"),admonCarrito.obtenerCarrito(usuario),admonProducto.obtenerProductoPorId(rs.getInt("id_producto")),rs.getInt("cantidad"),rs.getDouble("precio_unitario"));
                items.add(item);
            }
        }catch(Exception ex){
            logger.error("Error al obtener items del carrito del usuario {}", usuario.getId_usuario(), ex);
        }
        return items;
    }

    public boolean eliminarItemsCarrito(Integer idCarrito){
        try{
            String sql = String.format("DELETE FROM carrito_items WHERE id_carrito=%d",idCarrito);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar items del carrito {}", idCarrito, ex);
            return false;
        }
    }

    public boolean actualizarCantidadItem(CarritoItem item){
        try{
            String sql = String.format("UPDATE carrito_items set cantidad = '%s' WHERE id_item_carrito = %d",item.getCantidad(),item.getId_item_carrito());
            return !conexion.ejecutarInstruccion(sql);
        }catch (Exception ex){
            logger.error("Error al actualizar cantidad del item {}", item.getId_item_carrito(), ex);
            return false;
        }
    }
}

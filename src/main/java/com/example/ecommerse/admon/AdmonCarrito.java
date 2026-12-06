package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Carrito;
import com.example.ecommerse.pojos.CarritoItem;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.time.LocalDateTime;

public class AdmonCarrito {
    private BD conexion = BD.getBd();
    private Logger logger = LoggerFactory.getLogger(AdmonCarrito.class);


    public Integer obtenerCarritoActivo(Usuario usuario) {
        try {
            String sql = String.format("SELECT id_carrito FROM carritos WHERE id_usuario = %d", usuario.getId_usuario());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                return rs.getInt("id_carrito");
            }
        } catch (Exception ex) {
            logger.error("Error al obtener carrito activo del usuario {}", usuario.getId_usuario(), ex);
        }
        return null;
    }

    public Carrito obtenerCarrito(Usuario usuario) {
        try {
            String sql = String.format("SELECT * FROM carritos WHERE id_usuario = %d", usuario.getId_usuario());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                LocalDateTime fecha=convertirFechaEnvio(rs.getString("creado_en"));
                return new Carrito(rs.getInt("id_carrito"),usuario,fecha);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener carrito activo del usuario {}", usuario.getId_usuario(), ex);
        }
        return null;
    }

    public Integer crearCarrito(Usuario usuario) {
        try {
            LocalDateTime fecha=LocalDateTime.now();
            String sql = String.format("INSERT INTO carritos (id_usuario, creado_en) VALUES (%d, '%s')", usuario.getId_usuario(), fecha);
            conexion.ejecutarInstruccion(sql);
            return obtenerCarritoActivo(usuario);
        } catch (Exception ex) {
            logger.error("Error al crear carrito para usuario {}", usuario.getId_usuario(), ex);
            return null;
        }
    }

    public boolean eliminarCarrito(Usuario usuario) {
        try{
            String sql = String.format("DELETE FROM carritos WHERE id_usuario=%d",usuario.getId_usuario());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar carrito del usuario {}", usuario.getId_usuario(), ex);
            return false;
        }
    }

    public boolean agregarItem(Integer idCarrito, Producto producto, int cantidad) {
        try {
            String sqlRevisar = String.format("SELECT COUNT(*) AS total FROM carrito_items WHERE id_carrito = %d AND id_producto = %d", idCarrito, producto.getId_producto());
            ResultSet rs = BD.getBd().ejecutarConsulta(sqlRevisar);
            if (rs != null && rs.next()) {
                int total = rs.getInt("total");
                if (total > 0) {
                    return false;
                }
            }
            String sql = String.format("INSERT INTO carrito_items (id_carrito, id_producto, cantidad, precio_unitario) VALUES (%d, %d, %d, %.2f)", idCarrito, producto.getId_producto(), cantidad, producto.getPrecio_unitario());
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al agregar item {} al carrito {}", producto.getId_producto(), idCarrito, ex);
            return false;
        }
    }

    public boolean eliminarItem(CarritoItem carritoItem) {
        try{
            String sql=String.format("DELETE FROM carrito_items WHERE id_carrito=%d AND id_producto=%d", carritoItem.getCarrito().getId_carrito(),carritoItem.getProducto().getId_producto());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar item del carrito", ex);
            return false;
        }
    }

    public LocalDateTime convertirFechaEnvio(String fecha) {
        LocalDateTime fecha1 = null;
        if(fecha!=null && !fecha.equals("NULL")) {
            return LocalDateTime.parse(fecha);
        }
        return fecha1;
    }

}

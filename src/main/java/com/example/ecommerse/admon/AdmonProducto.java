package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonProducto {
    private BD conexion = BD.getBd();
    private AdmonCategoria admonCategoria = new AdmonCategoria();
    private Logger logger = LoggerFactory.getLogger(AdmonProducto.class);

    public LinkedList<Producto> obtenerProductosActivos() {
        LinkedList<Producto> productos = new LinkedList<>();
        try{
            String sql = "SELECT * FROM productos WHERE activo = 1";
            ResultSet rs = conexion.ejecutarConsulta(sql);

            while (rs != null && rs.next()) {
                Categoria categoria = admonCategoria.obtenerPorId(rs.getInt("id_categoria"));
                Producto producto = new Producto(rs.getInt("id_producto"), rs.getString("nombre"), rs.getString("descripcion"), rs.getString("sku"), categoria, rs.getDouble("precio_unitario"), rs.getInt("activo"));
                productos.add(producto);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener productos activos", ex);
        }
        return productos;
    }

    public LinkedList<Producto> obtenerProductos() {
        LinkedList<Producto> productos = new LinkedList<>();
        try{
            String sql = "SELECT * FROM productos";
            ResultSet rs = conexion.ejecutarConsulta(sql);

            while (rs != null && rs.next()) {
                Categoria categoria = admonCategoria.obtenerPorId(rs.getInt("id_categoria"));
                Producto producto = new Producto(rs.getInt("id_producto"), rs.getString("nombre"), rs.getString("descripcion"), rs.getString("sku"), categoria, rs.getDouble("precio_unitario"), rs.getInt("activo"));
                productos.add(producto);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener productos", ex);
        }
        return productos;
    }

    public LinkedList<Producto> obtenerProductosPorNombre(String nombre) {
        LinkedList<Producto> productos = new LinkedList<>();
        try{
            String sql = String.format("SELECT * FROM productos WHERE nombre LIKE '%%%s%%'", nombre);
            ResultSet rs = conexion.ejecutarConsulta(sql);

            while (rs != null && rs.next()) {
                Categoria categoria = admonCategoria.obtenerPorId(rs.getInt("id_categoria"));
                Producto producto = new Producto(rs.getInt("id_producto"), rs.getString("nombre"), rs.getString("descripcion"), rs.getString("sku"), categoria, rs.getDouble("precio_unitario"), rs.getInt("activo"));
                productos.add(producto);
            }
        }catch(Exception ex){
            logger.error("Error al buscar productos por nombre {}", nombre, ex);
        }
        return productos;
    }

    public Producto obtenerProductoPorId(Integer id) {
        try {
            String sql = String.format("SELECT * FROM productos WHERE id_producto = %d",id);
            ResultSet rs = conexion.ejecutarConsulta(sql);

            if (rs != null && rs.next()) {
                Categoria categoria = admonCategoria.obtenerPorId(rs.getInt("id_categoria"));
                return new Producto(rs.getInt("id_producto"), rs.getString("nombre"), rs.getString("descripcion"), rs.getString("sku"), categoria, rs.getDouble("precio_unitario"), rs.getInt("activo"));
            }
        } catch (Exception ex) {
            logger.error("Error al obtener producto por ID {}", id, ex);
        }
        return null;
    }

    public Producto obtenerProductoPorSku(String sku) {
        try {
            String sql = String.format("SELECT * FROM productos WHERE sku = '%s'",sku);
            ResultSet rs = conexion.ejecutarConsulta(sql);

            if (rs != null && rs.next()) {
                Categoria categoria = admonCategoria.obtenerPorId(rs.getInt("id_categoria"));
                return new Producto(rs.getInt("id_producto"), rs.getString("nombre"), rs.getString("descripcion"), rs.getString("sku"), categoria, rs.getDouble("precio_unitario"), rs.getInt("activo"));
            }
        } catch (Exception ex) {
            logger.error("Error al obtener producto por SKU {}", sku, ex);
        }
        return null;
    }

    public boolean eliminarProductosPorCategoria(Integer idCategoria) {
        try {
            String sql = String.format("DELETE FROM productos WHERE id_categoria = %d", idCategoria);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar productos por categoría {}", idCategoria, ex);
            return true;
        }
    }

    public boolean existeProductoPorSku(String sku) {
        try{
            String sql = String.format("SELECT * FROM productos WHERE sku = '%s'" , sku);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            return rs != null && rs.next();
        }catch(Exception ex){
            logger.error("Error al verificar SKU {}", sku, ex);
            return true;
        }
    }

    public boolean agregarProducto(Producto producto) {
        try {
            String sql = String.format("INSERT INTO productos (nombre,descripcion,sku,id_categoria,precio_unitario,activo) VALUES ('%s','%s','%s',%d,%f,%d)",producto.getNombre(),producto.getDescripcion(),producto.getSku(),producto.getCategoria().getId_categoria(),producto.getPrecio_unitario(),producto.getActivo());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar producto SKU {}", producto.getSku(), ex);
            return false;
        }
    }

    public boolean editarProducto(Producto producto) {
        try{
            String sql=String.format("UPDATE productos SET nombre='%s', descripcion='%s', sku='%s', id_categoria=%d, precio_unitario=%f WHERE id_producto=%d",producto.getNombre(),producto.getDescripcion(),producto.getSku(),producto.getCategoria().getId_categoria(),producto.getPrecio_unitario(),producto.getId_producto());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al editar producto ID {}", producto.getId_producto(), ex);
            return false;
        }
    }

    public boolean cambiarActivoProducto(Producto producto) {
        try{
            String sql;
            if(producto.getActivo()==1){
                sql=String.format("UPDATE productos SET activo=2 WHERE id_producto=%d",producto.getId_producto());
            }else{
                sql=String.format("UPDATE productos SET activo=1 WHERE id_producto=%d",producto.getId_producto());
            }
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al cambiar estado activo del producto ID {}", producto.getId_producto(), ex);
            return false;
        }
    }
}

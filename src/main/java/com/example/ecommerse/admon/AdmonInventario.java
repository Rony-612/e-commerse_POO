package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Inventario;
import com.example.ecommerse.pojos.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonInventario {
    private BD conexion=BD.getBd();
    private AdmonProducto admonProducto=new AdmonProducto();
    private Logger logger = LoggerFactory.getLogger(AdmonInventario.class);


    public LinkedList<Inventario> obtenerInventarios(){
        LinkedList<Inventario> inventarios = new LinkedList<>();
        try{
            String sql = "SELECT * FROM inventarios";
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Producto producto = admonProducto.obtenerProductoPorId(rs.getInt("id_producto"));
                Inventario inventario = new Inventario(rs.getInt("id_inventario"),producto,rs.getInt("stock_actual"),rs.getInt("stock_minimo"),rs.getInt("punto_reorden"));
                inventarios.add(inventario);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener inventarios", ex);
        }
        return inventarios;
    }

    public Inventario obtenerInventarioPorProducto(Integer idProducto){
        try{
            String sql = String.format("SELECT * FROM inventarios WHERE id_producto=%d", idProducto);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                Producto producto = admonProducto.obtenerProductoPorId(idProducto);
                return new Inventario(rs.getInt("id_inventario"), producto, rs.getInt("stock_actual"), rs.getInt("stock_minimo"), rs.getInt("punto_reorden"));
            }
            return null;
        }catch(Exception ex){
            logger.error("Error al obtener inventario por producto", ex);
            return null;
        }
    }

    public boolean crearInventario(Integer idProducto,Integer stockMinimo,Integer puntoReorden){
        try {
            String sql = String.format("INSERT INTO inventarios (id_producto,stock_actual,stock_minimo,punto_reorden) VALUES (%d,%d,%d,%d)",idProducto,0,stockMinimo,puntoReorden);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al crear inventario", ex);
            return false;
        }
    }

    public boolean eliminarInventario(Integer idProducto){
        try {
            String sql = String.format("DELETE FROM inventarios WHERE id_producto=%d", idProducto);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar inventario", ex);
            return false;
        }
    }

    public boolean descontarStock(Integer idProducto, int cantidad){
        try{
            String sql = String.format("UPDATE inventarios SET stock_actual = stock_actual - %d WHERE id_producto = %d", cantidad, idProducto);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al descontar stock", ex);
            return false;
        }
    }

    public boolean aumentarStock(Integer idProducto, int cantidad){
        try{
            String sql = String.format("UPDATE inventarios SET stock_actual = stock_actual + %d WHERE id_producto = %d", cantidad, idProducto);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al aumentar stock", ex);
            return false;
        }
    }
}

package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Categoria;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonCategoria {
    private BD conexion = BD.getBd();
    private Logger logger = LoggerFactory.getLogger(AdmonCategoria.class);


    public LinkedList<Categoria> obtenerCategorias() {
        LinkedList<Categoria> categorias = new LinkedList<>();
        try{
            String sql = "SELECT * FROM categorias";
            ResultSet rs = conexion.ejecutarConsulta(sql);

            while (rs != null && rs.next()) {
                Categoria categoria = new Categoria(rs.getInt("id_categoria"), rs.getString("nombre"), rs.getString("descripcion"));
                categorias.add(categoria);
            }
        }catch(Exception ex){
            logger.error("Error al obtener categorías", ex);
        }
        return categorias;
    }

    public Categoria obtenerPorId(Integer id) {
        Categoria categoria = null;
        try{
            String sql = String.format("SELECT id_categoria, nombre, descripcion FROM categorias WHERE id_categoria = %d", id);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                return new Categoria(rs.getInt("id_categoria"), rs.getString("nombre"), rs.getString("descripcion"));
            }
        }catch(Exception ex){
            logger.error("Error al obtener categoría con id {}", id, ex);
        }
        return null;
    }

    public boolean existeCategoria(String nombre,String descripcion) {
        try{
            String sql = String.format("SELECT * FROM categorias WHERE nombre = '%s' AND descripcion = '%s'" , nombre, descripcion);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            return rs != null && rs.next();
        }catch(Exception ex){
            logger.error("Error al verificar existencia de categoría '{}'", nombre, ex);
            return true;
        }
    }

    public boolean agregarCategoria(Categoria categoria) {
        try {
            String sql = String.format("INSERT INTO categorias (nombre,descripcion) VALUES ('%s','%s')",categoria.getNombre(),categoria.getDescripcion());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar categoría '{}'", categoria.getNombre(), ex);
            return false;
        }
    }

    public boolean editarCategoria(Categoria categoria) {
        try{
            String sql=String.format("UPDATE categorias SET nombre='%s', descripcion='%s' WHERE id_categoria=%d",categoria.getNombre(),categoria.getDescripcion(),categoria.getId_categoria());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al editar categoría '{}'", categoria.getNombre(), ex);
            return false;
        }
    }

    public boolean eliminarCategoria(Categoria categoria) {
        try {
            String sql = String.format("DELETE FROM categorias WHERE id_categoria=%d", categoria.getId_categoria());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar categoría '{}'", categoria.getNombre(), ex);
            return false;
        }
    }
}

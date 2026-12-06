package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Rol;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonRol {
    private BD conexion = BD.getBd();
    private Logger logger = LoggerFactory.getLogger(AdmonRol.class);

    public LinkedList<Rol> obtenerRoles(){
        LinkedList<Rol> roles = new LinkedList<>();
        try{
            String sql = "SELECT * FROM roles";
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while(rs!=null && rs.next()){
                Rol rol=new Rol(rs.getInt("id_rol"), rs.getString("nombre"));
                roles.add(rol);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener Roles",ex);
        }
        return roles;
    }

    public Rol obtenerPorNombre(String nombre) {
        try {
            String sql = String.format("SELECT id_rol, nombre FROM roles WHERE nombre = '%s'", nombre);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                return new Rol(rs.getInt("id_rol"), rs.getString("nombre"));
            }
        } catch (Exception ex) {
            logger.error("Error al obtener rol por nombre {}", nombre, ex);
        }
        return null;
    }

    public Rol obtenerPorId(int id) {
        try {
            String sql = String.format("SELECT id_rol, nombre FROM roles WHERE id_rol = %d", id);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                return new Rol(rs.getInt("id_rol"), rs.getString("nombre"));
            }
        } catch (Exception ex) {
            logger.error("Error al obtener rol por Id {}", id, ex);
        }
        return null;
    }
}

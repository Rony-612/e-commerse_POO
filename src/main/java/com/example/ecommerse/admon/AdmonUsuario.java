package com.example.ecommerse.admon;

import com.example.ecommerse.pojos.Rol;
import com.example.ecommerse.pojos.Usuario;
import com.example.ecommerse.bd.BD;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonUsuario {
    private BD conexion = BD.getBd();
    private Logger logger = LoggerFactory.getLogger(AdmonUsuario.class);

    public boolean existeCorreo(String correo) {
        try {
            String sql = String.format("SELECT id_usuario FROM usuarios WHERE correo = '%s'", correo);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            boolean existe = rs != null && rs.next();
            if (existe) {
                logger.warn("Intento de registro con correo ya existente: {}", correo);
            }
            return existe;
        } catch (Exception ex) {
            logger.error("Error en funcion existeCorreo para correo: {}", correo, ex);
            return true;
        }
    }

    public LinkedList<Usuario> obtenerUsuarios(Usuario usuario) {
        LinkedList<Usuario> usuarios = new LinkedList<>();
        try{
            String sql = String.format("SELECT * FROM usuarios WHERE id_usuario <> %d", usuario.getId_usuario());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while(rs!=null && rs.next()){
                int idRol = rs.getInt("id_rol");
                AdmonRol admRol = new AdmonRol();
                Rol rol=admRol.obtenerPorId(idRol);
                Usuario usuario1 = new Usuario(rs.getInt("id_usuario"),rs.getString("nombre"),rs.getString("correo"),rs.getString("contrasena"),rs.getInt("activo"),rol);
                usuarios.add(usuario1);
            }
        } catch (Exception ex) {
            logger.error("Error en funcion obtenerUsuarios");
        }
        return usuarios;
    }

    public Usuario obtenerUsuario(String correo, String contrasena) {
        try{
            String sql = String.format("SELECT * FROM usuarios WHERE correo = '%s' AND contrasena = '%s'", correo,contrasena);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if(rs!=null && rs.next()){
                int idRol = rs.getInt("id_rol");
                AdmonRol admRol = new AdmonRol();
                Rol rol=admRol.obtenerPorId(idRol);
                Usuario usuario = new Usuario(rs.getInt("id_usuario"),rs.getString("nombre"),rs.getString("correo"),rs.getString("contrasena"),rs.getInt("activo"),rol);
                if(rs.getInt("activo")==1){
                    return usuario;
                }else{
                    cambiarActivoUsuario(usuario);
                    return usuario;
                }
            }
        } catch (Exception ex) {
            logger.error("Error en funcion obtenerUsuario para correo: {}", correo, ex);
        }
        return null;
    }

    public Usuario obtenerUsuarioPorId(Integer idUsuario) {
        try {
            String sql = String.format("SELECT * FROM usuarios WHERE id_usuario = %d", idUsuario);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if(rs!=null && rs.next()){
                int idRol = rs.getInt("id_rol");
                AdmonRol admRol = new AdmonRol();
                Rol rol=admRol.obtenerPorId(idRol);
                Usuario usuario=new Usuario(rs.getInt("id_usuario"),rs.getString("nombre"),rs.getString("correo"),rs.getString("contrasena"),rs.getInt("activo"),rol);
                return usuario;
            }
        }catch (Exception ex) {
            logger.error("Error al obtener usuario por Id: {}", idUsuario, ex);
        }
        return null;
    }

    public boolean agregarUsuario(Usuario usuario) {
        try {
            String sql = String.format("INSERT INTO usuarios (nombre, correo, contrasena, activo, id_rol) VALUES ('%s','%s','%s',%d,%d)",usuario.getNombre(),usuario.getCorreo(),usuario.getContrasena(),usuario.getActivo(),usuario.getRol().getId_rol());
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al agregar usuario: {}", usuario.getCorreo(), ex);
            return false;
        }
    }

    public boolean actualizarContrasenaUsuario(Usuario usuario) {
        try{
            String sql = String.format("UPDATE usuarios set contrasena = '%s' WHERE id_usuario = %d",usuario.getContrasena(),usuario.getId_usuario());
            return !conexion.ejecutarInstruccion(sql);
        }catch (Exception ex){
            logger.error("Error actualizando contraseña del usuario: {}", usuario.getCorreo(), ex);
            return false;
        }
    }

    public boolean cambiarActivoUsuario(Usuario usuario) {
        try {
            String sql;
            if(usuario.getActivo()==1){
                sql = String.format("UPDATE usuarios set activo = %d WHERE id_usuario = %d",2,usuario.getId_usuario());
            }else{
                sql = String.format("UPDATE usuarios set activo = %d WHERE id_usuario = %d",1,usuario.getId_usuario());
            }
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error actualizando activo del usuario: {}", usuario.getCorreo(), ex);
            return false;
        }
    }
}

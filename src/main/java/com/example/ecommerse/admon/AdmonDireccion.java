package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Direccion;
import com.example.ecommerse.pojos.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonDireccion {
    private BD conexion = BD.getBd();
    private AdmonUsuario admonUsuario=new AdmonUsuario();
    private Logger logger = LoggerFactory.getLogger(AdmonDireccion.class);

    public LinkedList<Direccion> obtenerDirecionPorUsuario(Usuario usuario) {
        LinkedList<Direccion> direcciones = new LinkedList<>();
        try{
            String sql = String.format("SELECT * FROM direcciones WHERE id_usuario = %d", usuario.getId_usuario());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Direccion direccion = new Direccion(rs.getInt("id_direccion"),usuario,rs.getString("calle"),rs.getString("numero"),rs.getString("colonia"),rs.getString("ciudad"),rs.getString("estado"),rs.getString("codigo_postal"),rs.getString("pais"));
                direcciones.add(direccion);
            }
        }catch(Exception ex){
            logger.error("Error al consultar direcciones del usuario {}", usuario.getId_usuario(), ex);
        }
        return direcciones;
    }

    public Direccion obtenerDireccionPorId(Integer id){
        try{
            String sql = String.format("SELECT * FROM direcciones WHERE id_direccion = %d", id);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Usuario usuario=admonUsuario.obtenerUsuarioPorId(rs.getInt("id_usuario"));
                Direccion direccion = new Direccion(rs.getInt("id_direccion"),usuario,rs.getString("calle"),rs.getString("numero"),rs.getString("colonia"),rs.getString("ciudad"),rs.getString("estado"),rs.getString("codigo_postal"),rs.getString("pais"));
                return direccion;
            }
        } catch (Exception ex) {
            logger.error("Error al obtener dirección {}", id, ex);
        }
        return null;
    }

    public boolean agregarDireccion(Direccion direccion) {
        try {
            String sql = String.format("INSERT INTO direcciones (id_usuario, calle, numero, colonia, ciudad, estado, codigo_postal, pais) VALUES (%d,'%s','%s','%s','%s','%s','%s','%s')",direccion.getUsuario().getId_usuario(),direccion.getCalle(),direccion.getNumero(),direccion.getColonia(),direccion.getCiudad(),direccion.getEstado(),direccion.getCodigo_postal(),direccion.getPais());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar dirección para usuario {}", direccion.getUsuario().getId_usuario(), ex);
            return false;
        }
    }

    public boolean existeDireccion(String calle, String numero, String colonia, String ciudad, String estado, String codigo_postal, String pais) {
        try{
            String sql = String.format("SELECT * FROM direcciones WHERE calle = '%s' AND numero = '%s' AND colonia = '%s' AND ciudad = '%s' AND estado = '%s' AND codigo_postal = '%s' AND pais = '%s'" , calle, numero, colonia, ciudad, estado, codigo_postal, pais);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            return rs != null && rs.next();
        }catch(Exception ex){
            logger.error("Error al verificar existencia de dirección", ex);
            return true;
        }
    }

    public void eliminarDireccion(Integer idDireccion) {
        try {
            String sql = String.format("DELETE FROM direcciones WHERE id_direccion=%d", idDireccion);
            this.conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al eliminar dirección {}", idDireccion, ex);
        }
    }

    public boolean editarDireccion(Direccion direccion) {
        try{
            String sql=String.format("UPDATE direcciones SET calle='%s', numero='%s', colonia='%s', ciudad='%s', estado='%s', codigo_postal='%s', pais='%s' WHERE id_direccion=%d",direccion.getCalle(),direccion.getNumero(),direccion.getColonia(),direccion.getCiudad(),direccion.getEstado(),direccion.getCodigo_postal(),direccion.getPais(),direccion.getId_direccion());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al editar dirección {}", direccion.getId_direccion(), ex);
            return false;
        }
    }
}

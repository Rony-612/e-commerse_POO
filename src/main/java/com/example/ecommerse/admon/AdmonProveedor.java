package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Proveedor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.util.LinkedList;

public class AdmonProveedor {
    private BD conexion = BD.getBd();
    private Logger logger = LoggerFactory.getLogger(AdmonProveedor.class);

    public LinkedList<Proveedor> obtenerProveedores() {
        LinkedList<Proveedor> proveedores = new LinkedList<>();
        try{
            String sql = "SELECT * FROM proveedores";
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Proveedor provedor = new Proveedor(rs.getInt("id_proveedor"),rs.getString("nombre"),rs.getString("contacto"),rs.getString("telefono"),rs.getString("correo"),rs.getInt("activo"));
                proveedores.add(provedor);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener proveedores", ex);
        }
        return proveedores;
    }

    public LinkedList<Proveedor> obtenerProveedoresActivos() {
        LinkedList<Proveedor> proveedores = new LinkedList<>();
        try{
            String sql = "SELECT * FROM proveedores WHERE activo = 1";
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Proveedor provedor = new Proveedor(rs.getInt("id_proveedor"),rs.getString("nombre"),rs.getString("contacto"),rs.getString("telefono"),rs.getString("correo"),rs.getInt("activo"));
                proveedores.add(provedor);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener proveedores activos", ex);
        }
        return proveedores;
    }

    public Proveedor obtenerProveedorPorId(Integer id) {
        try{
            String sql = String.format("SELECT * FROM proveedores WHERE id_proveedor = %d",id);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if(rs != null && rs.next()){
                return new Proveedor(rs.getInt("id_proveedor"),rs.getString("nombre"),rs.getString("contacto"),rs.getString("telefono"),rs.getString("correo"),rs.getInt("activo"));
            }
            return null;
        }catch(Exception ex){
            logger.error("Error al obtener proveedor por ID {}", id, ex);
            return null;
        }
    }

    public boolean existeProveedor(Proveedor proveedor) {
        try{
            String sql = String.format("SELECT * FROM proveedores WHERE nombre = '%s' AND contacto = '%s' AND telefono = '%s' AND correo = '%s'" , proveedor.getNombre(),proveedor.getContacto(),proveedor.getTelefono(),proveedor.getCorreo());
            ResultSet rs = conexion.ejecutarConsulta(sql);
            return rs != null && rs.next();
        }catch(Exception ex){
            logger.error("Error al verificar existencia de proveedor {}", proveedor.getNombre(), ex);
            return true;
        }
    }

    public boolean agregarProveedor(Proveedor proveedor) {
        try {
            String sql = String.format("INSERT INTO proveedores (nombre,contacto,telefono,correo,activo) VALUES ('%s','%s','%s','%s',%d)",proveedor.getNombre(),proveedor.getContacto(),proveedor.getTelefono(),proveedor.getCorreo(),1);
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al agregar proveedor '{}'", proveedor.getNombre(), ex);
            return false;
        }
    }

    public boolean editarProveedor(Proveedor proveedor) {
        try{
            String sql=String.format("UPDATE proveedores SET nombre='%s', contacto='%s', telefono='%s', correo='%s' WHERE id_proveedor=%d",proveedor.getNombre(),proveedor.getContacto(),proveedor.getTelefono(),proveedor.getCorreo(),proveedor.getId_proveedor());
            return !conexion.ejecutarInstruccion(sql);
        }catch(Exception ex){
            logger.error("Error al editar proveedor ID {}", proveedor.getId_proveedor(), ex);
            return false;
        }
    }

    public boolean cambiarActivoProveedor(Proveedor proveedor) {
        try{
            String sql;
            if(proveedor.getActivo()==1){
                sql=String.format("UPDATE proveedores SET activo=2 WHERE id_proveedor=%d",proveedor.getId_proveedor());
            }else{
                sql=String.format("UPDATE proveedores SET activo=1 WHERE id_proveedor=%d",proveedor.getId_proveedor());
            }
            return !conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al cambiar estado activo del proveedor ID {}", proveedor.getId_proveedor(), ex);
            return false;
        }
    }
}

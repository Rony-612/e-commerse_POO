package com.example.ecommerse.bd;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class BD {
    private static BD bd=null;
    private Connection conexion = null;
    private Logger logger = LoggerFactory.getLogger(BD.class);

    private BD(){
        try{
            String con = Conexion.get("conexionBD");
            this.conexion = DriverManager.getConnection(con);
            logger.info("Conexión a base de datos exitosa.");
        }catch (Exception ex){
            logger.error("Error al conectar la base de datos.",ex);
        }
    }

    public static BD getBd(){
        if (bd == null) {
            bd = new BD();
        }
        return bd;
    }

    public void Cerrar(){
        try {
            if (bd != null) {
                bd.conexion.close();
                logger.info("Conexión a la base de datos cerrada correctamente.");
            }
        }catch (Exception ex){
            logger.error("Error al cerrar la conexión a la base de datos.", ex);
        }
    }

    public ResultSet ejecutarConsulta(String Consulta) {
        try {
            return this.conexion.createStatement().executeQuery(Consulta);
        } catch (Exception ex) {
            logger.error("Error al ejecutar consulta SQL: {}", Consulta, ex);
            return null;
        }
    }

    public Boolean ejecutarInstruccion(String Instruccion) {
        try {
            return this.conexion.createStatement().execute(Instruccion);
        } catch (Exception ex) {
            logger.error("Error al ejecutar instrucción SQL: {}", Instruccion, ex);
            return Boolean.FALSE;
        }
    }

    public Connection getConnection() {
        return conexion;
    }
}

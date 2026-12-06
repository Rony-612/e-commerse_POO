package com.example.ecommerse.admon;

import com.example.ecommerse.bd.BD;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.RecoAbasto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class AdmonRecoAbasto {
    private BD conexion= BD.getBd();
    private AdmonProducto admonProducto= new AdmonProducto();
    private AdmonInventario admonInventario= new AdmonInventario();
    private Logger logger = LoggerFactory.getLogger(AdmonRecoAbasto.class);


    public LinkedList<RecoAbasto> obtenerRecomendaciones(){
        LinkedList<RecoAbasto> recomendaciones = new LinkedList<>();
        try{
            String sql = "SELECT * FROM recomendaciones_abasto";
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                Producto producto = admonProducto.obtenerProductoPorId(rs.getInt("id_producto"));
                LocalDateTime fecha=convertirFechaEnvio(rs.getString("fecha_recomendacion"));
                RecoAbasto recomendacion= new RecoAbasto(rs.getInt("id_recomendacion"),producto,fecha,rs.getInt("stock_actual"),rs.getInt("demanda_esperada"),rs.getInt("cantidad_sugerida"),rs.getString("motivo"),rs.getInt("atendida"));
                recomendaciones.add(recomendacion);
            }
        } catch (Exception ex) {
            logger.error("Error al obtener recomendaciones de abasto", ex);
        }
        return recomendaciones;
    }

    public void generarRecomendaciones() {
        try {
            LinkedList<Producto> productos = admonProducto.obtenerProductosActivos();
            for (Producto producto : productos) {
                if (existeRecomendacionPendiente(producto.getId_producto())) {
                    continue;
                }
                int stockActual = obtenerStockActual(producto.getId_producto());
                int stockMinimo=obtenerStockMinimo(producto.getId_producto());
                int faltanteMinimo = Math.max(0, stockMinimo - stockActual);

                LinkedList<Integer> ventas = obtenerVentasUltimas4Semanas(producto.getId_producto());
                double demandaEsperada;
                if (ventas.isEmpty()) {
                    demandaEsperada = 0;
                } else {
                    int suma = 0;
                    for (int v : ventas){
                        suma += v;
                    }
                    demandaEsperada = (double) suma / ventas.size();
                }
                int faltanteDemanda = Math.max(0, (int)Math.ceil(demandaEsperada - stockActual));
                int cantidadSugerida = Math.max(faltanteMinimo, faltanteDemanda);
                if (cantidadSugerida == 0) {
                    continue;
                }
                String motivo;
                if (faltanteMinimo > 0 && faltanteDemanda > 0) {
                    motivo = "Stock por debajo del mínimo y demanda esperada no cubierta";
                } else if (faltanteMinimo > 0) {
                    motivo = "Stock por debajo del mínimo";
                } else {
                    motivo = "Stock menor a demanda esperada";
                }
                LocalDateTime fecha = LocalDateTime.now();
                insertarRecomendacion(producto.getId_producto(), fecha, stockActual, (int)Math.ceil(demandaEsperada), cantidadSugerida, motivo);
            }
        } catch (Exception ex) {
            logger.error("Error al generar recomendaciones de abasto", ex);
        }
    }

    private boolean existeRecomendacionPendiente(int idProducto){
        try {
            String sql = String.format("SELECT COUNT(*) AS total FROM recomendaciones_abasto WHERE id_producto = %d AND atendida = 0", idProducto);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (Exception ex) {
            logger.error("Error al comprobar recomendaciones pendientes para producto {}", idProducto, ex);
        }
        return false;
    }

    private int obtenerStockActual(int idProducto) {
        try {
            String sql = String.format("SELECT stock_actual FROM inventarios WHERE id_producto = %d", idProducto);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                return rs.getInt("stock_actual");
            }
        } catch (Exception ex) {
            logger.error("Error al obtener stock actual del producto {}", idProducto, ex);
        }
        return 0;
    }

    private int obtenerStockMinimo(int idProducto) {
        try {
            String sql = String.format("SELECT stock_minimo FROM inventarios WHERE id_producto = %d", idProducto);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            if (rs != null && rs.next()) {
                return rs.getInt("stock_minimo");
            }
        } catch (Exception ex) {
            logger.error("Error al obtener stock mínimo del producto {}", idProducto, ex);
        }
        return 0;
    }

    private LinkedList<Integer> obtenerVentasUltimas4Semanas(int idProducto) {
        LinkedList<Integer> ventas = new LinkedList<>();
        try {
            String sql = String.format("SELECT unidades_vendidas FROM ventas_semanales WHERE id_producto = %d ORDER BY anio_semana DESC LIMIT 4", idProducto);
            ResultSet rs = conexion.ejecutarConsulta(sql);
            while (rs != null && rs.next()) {
                ventas.add(rs.getInt("unidades_vendidas"));
            }
        } catch (Exception ex) {
            logger.error("Error al obtener ventas de últimas 4 semanas para producto {}", idProducto, ex);
        }
        return ventas;
    }

    private void insertarRecomendacion(int idProducto,LocalDateTime fecha, int stockActual, int demandaEsperada, int cantidadSugerida, String motivo) {
        try {
            String sql = String.format("INSERT INTO recomendaciones_abasto (id_producto, fecha_recomendacion, stock_actual, demanda_esperada, cantidad_sugerida, motivo, atendida) VALUES (%d, '%s', %d, %d, %d, '%s', %d)",idProducto,fecha,stockActual,demandaEsperada,cantidadSugerida,motivo,0);
            conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al insertar recomendación para producto {}", idProducto, ex);
        }
    }

    public void marcarRecomendacionComoAtendida(int idRecomendacion) {
        try {
            String sql = String.format("UPDATE recomendaciones_abasto SET atendida = 1 WHERE id_recomendacion = %d", idRecomendacion);
            conexion.ejecutarInstruccion(sql);
        } catch (Exception ex) {
            logger.error("Error al marcar recomendación {} como atendida", idRecomendacion, ex);
        }
    }

    public LocalDateTime convertirFechaEnvio(String fecha) {
        LocalDateTime fechaEntrega = null;
        if(fecha!=null && !fecha.equals("NULL")) {
            return LocalDateTime.parse(fecha);
        }
        return fechaEntrega;
    }
}

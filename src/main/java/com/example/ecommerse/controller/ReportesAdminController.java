package com.example.ecommerse.controller;

import com.example.ecommerse.bd.BD;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.layout.AnchorPane;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class ReportesAdminController {
    @FXML
    private DatePicker fechaInicio;
    @FXML
    private DatePicker fechaFin;
    @FXML
    private AnchorPane paneFechas;
    private BD conexion=BD.getBd();


    public void onClicVentas(ActionEvent actionEvent) {
        paneFechas.setVisible(true);
    }

    public void reset(){
        paneFechas.setVisible(false);
    }

    public void onClicInventario(ActionEvent actionEvent) {
        try{
            Connection conn = conexion.getConnection();
            JasperReport reporte = (JasperReport) JRLoader.loadObject(getClass().getResource("/reportes/Reporte_inventarios.jasper"));
            JasperPrint print = JasperFillManager.fillReport(reporte, null, conn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setVisible(true);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicRecomendaciones(ActionEvent actionEvent) {
        try {
            Connection conn = conexion.getConnection();
            JasperReport reporte = (JasperReport) JRLoader.loadObject(getClass().getResource("/reportes/reporte_recomendaciones.jasper"));
            JasperPrint print = JasperFillManager.fillReport(reporte, null, conn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setVisible(true);
        } catch (Exception ex) {
            System.err.println(ex);
        }
    }

    public void onClicGenerar(ActionEvent actionEvent) {
        if (fechaInicio.getValue() == null || fechaFin.getValue() == null) {
            mostrar("Debe seleccionar una fecha de inicio y una fecha de fin");
            return;
        }
        LocalDate fechaI = fechaInicio.getValue();
        LocalDate fechaF = fechaFin.getValue();
        if (fechaI.isAfter(fechaF)) {
            mostrar("La fecha inicial no puede ser mayor que la final");
            return;
        }
        try {
            Connection conn=conexion.getConnection();
            JasperReport reporte = (JasperReport) JRLoader.loadObject(getClass().getResource("/reportes/reporte_ventas_periodo.jasper"));
            Map<String, Object> params = new HashMap<>();
            String fechaInicio1 = fechaInicio.getValue().toString() + "T00:00:00";
            String fechaFin1 = fechaFin.getValue().toString() + "T23:59:59";
            params.put("fecha_inicio",fechaInicio1);
            params.put("fecha_fin", fechaFin1);
            JasperPrint print = JasperFillManager.fillReport(reporte, params, conn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setVisible(true);
            reset();
        } catch (Exception ex) {
            System.err.println(ex);;
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

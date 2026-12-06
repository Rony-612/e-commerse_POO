package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonProveedor;
import com.example.ecommerse.pojos.Proveedor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class ProveedoresAdminEditarController {
    @FXML
    private TextField textNombre;
    @FXML
    private TextField textContacto;
    @FXML
    private TextField textTelefono;
    @FXML
    private TextField textCorreo;
    @FXML
    private AnchorPane panePequeno;
    private Proveedor proveedor;
    private AdmonProveedor admonProveedor=new AdmonProveedor();

    public void setProveedor(Proveedor proveedor) {
        this.proveedor=proveedor;
        textNombre.setText(proveedor.getNombre());
        textContacto.setText(proveedor.getContacto());
        textTelefono.setText(proveedor.getTelefono());
        textCorreo.setText(proveedor.getCorreo());
    }

    public void onClicEditar(ActionEvent actionEvent) {
        if(textNombre.getText().isEmpty() || textContacto.getText().isEmpty() || textTelefono.getText().isEmpty() || textCorreo.getText().isEmpty()){
            mostrar("Debe llenar todos los campos");
            return;
        }
        proveedor.setNombre(textNombre.getText());
        proveedor.setContacto(textContacto.getText());
        proveedor.setTelefono(textTelefono.getText());
        proveedor.setCorreo(textCorreo.getText());
        if(admonProveedor.existeProveedor(proveedor)){
            mostrar("El proveedor ya existe");
            return;
        }
        if(admonProveedor.editarProveedor(proveedor)){
            mostrar("Proveedor editado correctamente");
        }else{
            mostrar("Error al editar proveedor");
        }
        volver();
    }

    public void volver(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/proveedores-admin.fxml"));
            Parent vista = loader.load();
            ProveedoresAdminController proveedoresAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicVolver(ActionEvent actionEvent) {
        volver();
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}


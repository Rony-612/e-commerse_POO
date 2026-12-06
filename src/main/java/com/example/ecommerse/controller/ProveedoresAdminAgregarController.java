package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCategoria;
import com.example.ecommerse.admon.AdmonInventario;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.admon.AdmonProveedor;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Proveedor;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class ProveedoresAdminAgregarController {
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
    private AdmonProveedor admonProveedor=new AdmonProveedor();


    public void onClicAgregar(ActionEvent actionEvent) {
        if(textNombre.getText().isEmpty() || textContacto.getText().isEmpty() || textTelefono.getText().isEmpty() || textCorreo.getText().isEmpty()){
            mostrar("Debe llenar todos los campos");
            return;
        }
        Proveedor proveedor = new Proveedor(textNombre.getText(),textContacto.getText(),textTelefono.getText(),textCorreo.getText(),1);
        if(admonProveedor.existeProveedor(proveedor)){
            mostrar("El proveedor ya existe");
            return;
        }
        if(admonProveedor.agregarProveedor(proveedor)){
            mostrar("Proveedor agregado correctamente");
        }else{
            mostrar("Error al agregar proveedor");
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

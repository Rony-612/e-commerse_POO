package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonInventario;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Producto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class ProductosAdminCambiarController {
    @FXML
    private TextField textStock;
    @FXML
    private TextField textReorden;
    @FXML
    private AnchorPane panePequeno;
    private Producto producto;
    private AdmonProducto admonProducto=new AdmonProducto();
    private AdmonInventario admonInventario=new AdmonInventario();

    public void setProducto(Producto producto) {
        this.producto=producto;
    }


    public void onClicCambiar(ActionEvent actionEvent) {
        if(textStock.getText().isEmpty()|| textReorden.getText().isEmpty()) {
            mostrar("Debe llenar todos los campos");
        }
        try{
            Integer stock=Integer.valueOf(textStock.getText());
            if(stock<0){
                mostrar("El stock minimo ingresado no es valido");
                return;
            }
            Integer reorden=Integer.valueOf(textReorden.getText());
            if(reorden<0){
                mostrar("El punto reorden ingresado no es valido");
                return;
            }
            if(admonProducto.cambiarActivoProducto(producto)){
                if(admonInventario.crearInventario(producto.getId_producto(),stock,reorden)){
                    mostrar("Se cambio el activo del producto y se creo su inventario correctamente");
                }else{
                    mostrar("Error al crear inventario del producto al cambiar su activo");
                }
            }else{
                mostrar("Error al cambiar el activo del producto");
            }
            volver();
        } catch (Exception ex) {
            System.err.println(ex);
            mostrar("Debe ingresar numeros enteros");
        }
    }

    public void volver(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/productos-admin.fxml"));
            Parent vista = loader.load();
            ProductosAdminController productosAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

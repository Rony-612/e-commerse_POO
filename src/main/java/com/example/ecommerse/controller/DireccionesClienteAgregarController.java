package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonDireccion;
import com.example.ecommerse.pojos.Direccion;
import com.example.ecommerse.pojos.Pedido;
import com.example.ecommerse.pojos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class DireccionesClienteAgregarController {
    @FXML
    private TextField textCalle;
    @FXML
    private TextField textNumero;
    @FXML
    private TextField textColonia;
    @FXML
    private TextField textCiudad;
    @FXML
    private TextField textEstado;
    @FXML
    private TextField textPais;
    @FXML
    private TextField textCodigoPostal;
    @FXML
    private AnchorPane panePequeno;
    private Usuario usuario;
    private AdmonDireccion admonDireccion = new AdmonDireccion();
    private Integer estado;
    private Pedido pedido=null;

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public void guardarDireccion(ActionEvent event) {
        if (textCalle.getText().isEmpty() || textNumero.getText().isEmpty() || textColonia.getText().isEmpty() || textCiudad.getText().isEmpty() || textEstado.getText().isEmpty() || textPais.getText().isEmpty() || textCodigoPostal.getText().isEmpty()) {
            mostrar("Debe llenar todos los campos.");
            return;
        }

        if(admonDireccion.existeDireccion(textCalle.getText(),textNumero.getText(),textColonia.getText(),textCiudad.getText(),textEstado.getText(),textCodigoPostal.getText(),textPais.getText())){
            mostrar("Esta direccion ya esta registrada");
            return;
        }
        Direccion direccion = new Direccion(usuario,textCalle.getText(),textNumero.getText(),textColonia.getText(),textCiudad.getText(),textEstado.getText(),textCodigoPostal.getText(),textPais.getText());
        if(admonDireccion.agregarDireccion(direccion)){
            mostrar("Direccion agregada exitosamente.");
            try{
                if(estado == 1) {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/direcciones-cliente.fxml"));
                    Parent vista = loader.load();
                    DireccionesClienteController direccionesController = loader.getController();
                    direccionesController.setUsuario(this.usuario);
                    direccionesController.cargarDirecciones();
                    panePequeno.getChildren().setAll(vista);
                    AnchorPane.setTopAnchor(vista, 0.0);
                    AnchorPane.setBottomAnchor(vista, 0.0);
                    AnchorPane.setLeftAnchor(vista, 0.0);
                    AnchorPane.setRightAnchor(vista, 0.0);
                }else{
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/carrito-cliente-pago.fxml"));
                    Parent vista = loader.load();
                    CarritoClientePagoController carritoClientePagoController = loader.getController();
                    carritoClientePagoController.setUsuario(usuario);
                    carritoClientePagoController.setPedido(pedido);
                    carritoClientePagoController.cargarDirecciones();
                    panePequeno.getChildren().setAll(vista);
                    AnchorPane.setTopAnchor(vista, 0.0);
                    AnchorPane.setBottomAnchor(vista, 0.0);
                    AnchorPane.setLeftAnchor(vista, 0.0);
                    AnchorPane.setRightAnchor(vista, 0.0);
                }
            } catch (Exception ex) {
                System.err.println(ex);
            }
        }else{
            mostrar("Error al agregar direccion.");
        }
    }

    public void onClicAgregarDireccion(ActionEvent actionEvent) {
        guardarDireccion(actionEvent);
    }

    public void onClicVolver(ActionEvent actionEvent) {
        try {
            if(estado == 1) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/direcciones-cliente.fxml"));
                Parent vista = loader.load();
                DireccionesClienteController direccionesController = loader.getController();
                direccionesController.setUsuario(this.usuario);
                direccionesController.cargarDirecciones();
                panePequeno.getChildren().setAll(vista);
                AnchorPane.setTopAnchor(vista, 0.0);
                AnchorPane.setBottomAnchor(vista, 0.0);
                AnchorPane.setLeftAnchor(vista, 0.0);
                AnchorPane.setRightAnchor(vista, 0.0);
            }else{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/carrito-cliente-pago.fxml"));
                Parent vista = loader.load();
                CarritoClientePagoController carritoClientePagoController = loader.getController();
                carritoClientePagoController.setUsuario(usuario);
                carritoClientePagoController.setPedido(pedido);
                carritoClientePagoController.cargarDirecciones();
                panePequeno.getChildren().setAll(vista);
                AnchorPane.setTopAnchor(vista, 0.0);
                AnchorPane.setBottomAnchor(vista, 0.0);
                AnchorPane.setLeftAnchor(vista, 0.0);
                AnchorPane.setRightAnchor(vista, 0.0);
            }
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

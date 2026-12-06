package com.example.ecommerse.controller;


import com.example.ecommerse.admon.AdmonDireccion;
import com.example.ecommerse.pojos.Direccion;
import com.example.ecommerse.pojos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class DireccionesClienteEditarController {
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
    private Direccion direccion;
    private AdmonDireccion admonDireccion=new AdmonDireccion();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
        textCalle.setText(direccion.getCalle());
        textNumero.setText(direccion.getNumero());
        textColonia.setText(direccion.getColonia());
        textCiudad.setText(direccion.getCiudad());
        textEstado.setText(direccion.getEstado());
        textPais.setText(direccion.getPais());
        textCodigoPostal.setText(direccion.getCodigo_postal());
    }

    public void onClicEditarDireccion(ActionEvent actionEvent) {
        if (textCalle.getText().isEmpty() || textNumero.getText().isEmpty() || textColonia.getText().isEmpty() || textCiudad.getText().isEmpty() || textEstado.getText().isEmpty() || textPais.getText().isEmpty() || textCodigoPostal.getText().isEmpty()) {
            mostrar("Debe llenar todos los campos.");
            return;
        }

        if(admonDireccion.existeDireccion(textCalle.getText(),textNumero.getText(),textColonia.getText(),textCiudad.getText(),textEstado.getText(),textCodigoPostal.getText(),textPais.getText())){
            mostrar("Esta direccion ya esta registrada");
            return;
        }
        direccion.setCalle(textCalle.getText());
        direccion.setNumero(textNumero.getText());
        direccion.setColonia(textColonia.getText());
        direccion.setCiudad(textCiudad.getText());
        direccion.setEstado(textEstado.getText());
        direccion.setPais(textPais.getText());
        direccion.setCodigo_postal(textCodigoPostal.getText());

        if(admonDireccion.editarDireccion(direccion)){
            mostrar("Direccion editada exitosamente");
        }else{
            mostrar("No se ha podido editar la direccion. Intentelo mas tarde.");
        }
        try {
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
        }catch(Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicVolver(ActionEvent actionEvent) {
        try{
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

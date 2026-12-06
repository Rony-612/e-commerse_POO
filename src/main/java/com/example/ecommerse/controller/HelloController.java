package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonUsuario;
import com.example.ecommerse.pojos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class HelloController {
    @FXML
    private TextField textEmail;
    @FXML
    private PasswordField textContrasena;
    @FXML
    private AnchorPane panelPrincipal;
    private AdmonUsuario admonUsuario = new AdmonUsuario();
    private Logger logger = LoggerFactory.getLogger(HelloController.class);

    private void login(){
        if (textEmail.getText().isEmpty() || textContrasena.getText().isEmpty()) {
            mostrar("Debe llenar todos los campos.");
            return;
        }
        Usuario usuario = admonUsuario.obtenerUsuario(textEmail.getText(), textContrasena.getText());
        if (usuario == null) {
            logger.warn("Login fallido: correo o contraseña incorrectos ({})", textEmail.getText());
            mostrar("Correo o contraseña incorrectos.");
            return;
        }
        logger.info("Login exitoso para el usuario: {} (rol: {})", usuario.getCorreo(), usuario.getRol().getNombre());
        if (usuario.getRol().getNombre().equals("CLIENTE")) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/menu-cliente.fxml"));
                Parent vista = loader.load();
                ClienteController clienteController = loader.getController();
                clienteController.setUsuario(usuario);
                panelPrincipal.getChildren().setAll(vista);
            }catch (Exception ex){
                logger.error("Error al cargar la vista del cliente.", ex);
            }
        }else{
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/menu-admin.fxml"));
                Parent vista = loader.load();
                AdminController adminController = loader.getController();
                adminController.setUsuario(usuario);
                panelPrincipal.getChildren().setAll(vista);
            }catch (Exception ex){
                logger.error("Error al cargar la vista del cliente.", ex);
            }
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void onClicIniciarSesion(ActionEvent actionEvent) {
        login();
    }

    public void onClicRegistrarse(ActionEvent actionEvent) {
        try {
            Parent registro = FXMLLoader.load(getClass().getResource("/com/example/ecommerse/registro.fxml"));
            panelPrincipal.getChildren().setAll(registro);
        }catch (Exception ex){
            logger.error("Error al cargar la vista de registro.", ex);
        }
    }
}

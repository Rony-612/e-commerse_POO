package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonRol;
import com.example.ecommerse.admon.AdmonUsuario;
import com.example.ecommerse.pojos.Rol;
import com.example.ecommerse.pojos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;


public class RegistroController {
    @FXML
    private TextField textNombre;
    @FXML
    private TextField textEmail;
    @FXML
    private PasswordField textContrasena;
    private AdmonUsuario admon = new AdmonUsuario();
    private Logger logger = LoggerFactory.getLogger(RegistroController.class);

    @FXML
    private void guardarUsuario(ActionEvent event) {

        if (textNombre.getText().isEmpty() || textEmail.getText().isEmpty() || textContrasena.getText().isEmpty()) {
            mostrar("Debe llenar todos los campos.");
            return;
        }

        if (admon.existeCorreo(textEmail.getText())) {
            mostrar("Este correo ya está registrado.");
            return;
        }
        AdmonRol admRol = new AdmonRol();
        Rol rolCliente = admRol.obtenerPorNombre("CLIENTE");
        Usuario usuario = new Usuario(textNombre.getText(), textEmail.getText(), textContrasena.getText(), 1,rolCliente);

        if (admon.agregarUsuario(usuario)) {
            logger.info("Se registro un nuevo usuario correctamente.{}", usuario.getCorreo());
            mostrar("Registro completado. Inicia sesión.");
            try {
                Parent login = FXMLLoader.load(getClass().getResource("/com/example/ecommerse/hello-view.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(login));
                stage.show();
            } catch (Exception ex) {
                logger.error("Error al cargar la vista de login.", ex);
            }
        } else {
            mostrar("Error al registrar.");
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void limpiarCampos() {
        textNombre.clear();
        textEmail.clear();
        textContrasena.clear();
    }


    public void onClicVolver(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/hello-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (Exception ex) {
            logger.error("Error al cargar la vista de login.", ex);
        }
    }

    public void onClicRegistrarse(ActionEvent actionEvent) {
        guardarUsuario(actionEvent);
    }
}

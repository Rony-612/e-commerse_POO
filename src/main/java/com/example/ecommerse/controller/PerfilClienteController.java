package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonUsuario;
import com.example.ecommerse.pojos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


public class PerfilClienteController {
    @FXML
    private Label labelNombre;
    @FXML
    private Label labelCorreo;
    @FXML
    private AnchorPane paneContrasena;
    @FXML
    private TextField textNuevaContrasena;
    private Usuario usuario;
    private AdmonUsuario admonUsuario= new AdmonUsuario() ;

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        labelNombre.setText(usuario.getNombre());
        labelCorreo.setText(usuario.getCorreo());
    }

    public void onClicCerrarSesion(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/hello-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (Exception ex) {
            System.err.println(ex);
        }
    }

    public void onClicCambiarContrasena(ActionEvent actionEvent) {
        paneContrasena.setVisible(true);
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void onClicCambiar(ActionEvent actionEvent) {
        if(textNuevaContrasena.getText().isEmpty()){
            mostrar("No introdujo una nueva contraseña");
            paneContrasena.setVisible(false);
        }
        else{
            usuario.setContrasena(textNuevaContrasena.getText());
            if(admonUsuario.actualizarContrasenaUsuario(usuario)){
                mostrar("Se cambio su contraseña correctamente.");
            }else{
                mostrar("Error al cambiar su contraseña, intentelo mas tarde.");
            }
            paneContrasena.setVisible(false);
        }
    }
}

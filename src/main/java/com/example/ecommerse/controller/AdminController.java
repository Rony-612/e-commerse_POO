package com.example.ecommerse.controller;

import com.example.ecommerse.pojos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class AdminController {
    @FXML
    private AnchorPane panePequeno;
    private Usuario usuario;

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        mostrarBienvenida();
    }

    private void mostrarBienvenida() {
        Label saludo = new Label("Hola, " + usuario.getNombre());
        saludo.setStyle("-fx-font-size: 28px; -fx-font-weight: 700;");
        saludo.setLayoutX(220);
        saludo.setLayoutY(125);
        panePequeno.getChildren().setAll(saludo);
    }

    public void onClicPerfil(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/perfil-admin.fxml"));
            Parent vista = loader.load();
            PerfilAdminController perfilController = loader.getController();
            perfilController.setUsuario(usuario);
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicCategorias(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/categorias-admin.fxml"));
            Parent vista = loader.load();
            CategoriasAdminController categoriasController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicProductos(ActionEvent actionEvent) {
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

    public void onClicUsuarios(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/usuarios-admin.fxml"));
            Parent vista = loader.load();
            UsuariosAdminController usuariosAdminController = loader.getController();
            usuariosAdminController.setUsuario(usuario);
            usuariosAdminController.cargarUsuarios();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicProveedores(ActionEvent actionEvent) {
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

    public void onClicInventario(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/inventarios-admin.fxml"));
            Parent vista = loader.load();
            InventariosAdminController inventariosAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }


    public void onClicEnvios(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/envios-admin.fxml"));
            Parent vista = loader.load();
            EnviosAdminController enviosAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicCompras(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/compras-admin.fxml"));
            Parent vista = loader.load();
            ComprasAdminController comprasAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicRecomendaciones(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/recomendaciones-admin.fxml"));
            Parent vista = loader.load();
            RecomendacionesAdminController recomendacionesAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicReportes(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/reportes-admin.fxml"));
            Parent vista = loader.load();
            ReportesAdminController reportesAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

}

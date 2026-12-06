package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;




public class ClienteController {
    @FXML
    private TextField textBusqueda;
    @FXML
    private AnchorPane panePequeno;
    @FXML
    private AnchorPane panelPrincipal;
    private Usuario usuario;


    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        mostrarBienvenida();
    }

    private void mostrarBienvenida() {
        Label saludo = new Label("Hola, " + usuario.getNombre());
        saludo.setStyle("-fx-font-size: 28px; -fx-font-weight: 700;");
        saludo.setLayoutX(160);
        saludo.setLayoutY(160);
        panePequeno.getChildren().setAll(saludo);
    }

    public void onClicCarrito(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/carrito-cliente.fxml"));
            Parent vista = loader.load();
            CarritoClienteController carritoController = loader.getController();
            carritoController.setUsuario(usuario);
            carritoController.cargarItems();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicPerfil(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/perfil-cliente.fxml"));
            Parent vista = loader.load();
            PerfilClienteController perfilController = loader.getController();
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

    public void onClicInicio(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/inicio-cliente.fxml"));
            Parent vista = loader.load();
            InicioClienteController inicioController = loader.getController();
            inicioController.setUsuario(usuario);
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/categorias-cliente.fxml"));
            Parent vista = loader.load();
            CategoriasClienteController categoriasController = loader.getController();
            categoriasController.setUsuario(usuario);
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicPedidos(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/pedidos-cliente.fxml"));
            Parent vista = loader.load();
            PedidosClienteController pedidosController = loader.getController();
            pedidosController.setUsuario(this.usuario);
            pedidosController.cargarPedidos();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicDirecciones(ActionEvent actionEvent) {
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
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicBuscar(ActionEvent actionEvent) {
        if(!textBusqueda.getText().isEmpty()){
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/busqueda-cliente.fxml"));
                Parent vista = loader.load();
                BusquedaClienteController busquedaController = loader.getController();
                busquedaController.setUsuario(usuario);
                busquedaController.setNombreProducto(textBusqueda.getText());
                busquedaController.cargarProductos();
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

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void onClicEnvios(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/envios-cliente.fxml"));
            Parent vista = loader.load();
            EnviosClienteController enviosController = loader.getController();
            enviosController.setUsuario(this.usuario);
            enviosController.cargarEnvios();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        } catch (Exception ex) {
            System.err.println(ex);
        }
    }
}

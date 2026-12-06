package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonUsuario;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class UsuariosAdminController {
    @FXML
    private TableView<Usuario> tablaUsuarios;
    @FXML
    private Button botonCambiar;
    @FXML
    private AnchorPane panePequeno;
    private Usuario usuario;
    private ObservableList<Usuario> listaUsuarios;
    private Estado estadoActual;
    private AdmonUsuario admonUsuario=new AdmonUsuario();

    public UsuariosAdminController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void setUsuario(Usuario usuario){
        this.usuario=usuario;
    }

    public void initialize(){
        TableColumn<Usuario, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id_usuario"));
        TableColumn<Usuario, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<Usuario, String> colCorreo = new TableColumn<>("Correo");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        TableColumn<Usuario, Integer> colActivo = new TableColumn<>("Activo");
        colActivo.setCellValueFactory(new PropertyValueFactory<>("activo"));
        TableColumn<Usuario, Integer> colRol = new TableColumn<>("Rol");
        colRol.setCellValueFactory(new PropertyValueFactory<>("rol"));
        tablaUsuarios.getColumns().addAll(colId, colNombre, colCorreo, colActivo, colRol);
    }

    public void cargarUsuarios(){
        listaUsuarios = FXCollections.observableArrayList();
        listaUsuarios.addAll(admonUsuario.obtenerUsuarios(usuario));
        tablaUsuarios.setItems(listaUsuarios);

        this.estadoActual = Estado.NAVEGAR;

        botonCambiar.setDisable(true);
        tablaUsuarios.getSelectionModel().clearSelection();
    }

    public void clicTablaUsuarios(MouseEvent mouseEvent) {
        Usuario usuario = tablaUsuarios.getSelectionModel().getSelectedItem();
        if(usuario != null){
            this.estadoActual = Estado.ELEGIR;
            botonCambiar.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonCambiar.setDisable(true);
        }
    }

    public void onClicAgregar(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/usuarios-admin-agregar.fxml"));
            Parent vista = loader.load();
            UsuariosAdminAgregarController usuariosAgregarController = loader.getController();
            usuariosAgregarController.setUsuario(usuario);
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicCambiar(ActionEvent actionEvent) {
        Usuario usuario = tablaUsuarios.getSelectionModel().getSelectedItem();
        if(admonUsuario.cambiarActivoUsuario(usuario)){
            mostrar("Se cambio el activo del usuario correctamente");
        }else{
            mostrar("Error al cambiar el activo del usuario");
        }
        cargarUsuarios();
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

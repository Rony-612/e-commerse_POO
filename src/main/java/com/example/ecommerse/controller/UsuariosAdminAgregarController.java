package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonRol;
import com.example.ecommerse.admon.AdmonUsuario;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Rol;
import com.example.ecommerse.pojos.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class UsuariosAdminAgregarController {
    @FXML
    private TextField textNombre;
    @FXML
    private TextField textCorreo;
    @FXML
    private TextField textContrasena;
    @FXML
    private TableView<Rol> tablaRoles;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Rol> listaRoles;
    private Estado estadoActual=Estado.NAVEGAR;
    private AdmonRol admonRol=new AdmonRol();
    private AdmonUsuario admonUsuario=new AdmonUsuario();
    private Usuario usuario;

    public UsuariosAdminAgregarController() {
        this.estadoActual=Estado.NAVEGAR;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario=usuario;
    }

    public void initialize(){
        TableColumn<Rol, Integer> colID = new TableColumn<>("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("id_rol"));
        TableColumn<Rol, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        tablaRoles.getColumns().addAll(colID, colNombre);

        cargarCategorias();
    }

    public void cargarCategorias(){
        listaRoles = FXCollections.observableArrayList();
        listaRoles.addAll(admonRol.obtenerRoles());
        tablaRoles.setItems(listaRoles);
    }
    public void onClicAgregar(ActionEvent actionEvent) {
        Rol rol = tablaRoles.getSelectionModel().getSelectedItem();
        if(textNombre.getText().isEmpty() || textCorreo.getText().isEmpty() ||  textContrasena.getText().isEmpty() || rol==null){
            mostrar("Debe llenar todos los campos y seleccionar un rol.");
            return;
        }
        if(admonUsuario.existeCorreo(textCorreo.getText())){
            mostrar("El correo ingresado ya esta registrado");
            return;
        }
        Usuario usuario=new Usuario(textNombre.getText(),textCorreo.getText(),textContrasena.getText(),1,rol);
        if(admonUsuario.agregarUsuario(usuario)){
            mostrar("Usuario agregado correctamente");
        }else{
            mostrar("Error al agregar usuario");
        }
        volver();
    }

    public void volver(){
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

    public void onClicVolver(ActionEvent actionEvent) {
        volver();
    }

    public void clicTablaRoles(MouseEvent mouseEvent) {
        Rol rol = tablaRoles.getSelectionModel().getSelectedItem();
        if(rol != null){
            this.estadoActual = Estado.ELEGIR;
        } else {
            this.estadoActual = Estado.NAVEGAR;
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

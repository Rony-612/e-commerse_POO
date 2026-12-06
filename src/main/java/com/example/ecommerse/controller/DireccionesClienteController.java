package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonDireccion;
import com.example.ecommerse.pojos.Direccion;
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

public class DireccionesClienteController {
    @FXML
    private AnchorPane panePequeno;
    @FXML
    private Button botonEditar;
    @FXML
    private Button botonEliminar;
    @FXML
    private TableView<Direccion> tablaDirecciones;
    private Usuario usuario;
    private ObservableList<Direccion> listaDirecciones;
    private AdmonDireccion admonDireccion = new AdmonDireccion();
    private Estado estadoActual;

    public DireccionesClienteController() {
        this.estadoActual=Estado.NAVEGAR;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void initialize(){
        TableColumn<Direccion, String> colCalle = new TableColumn<>("Calle");
        colCalle.setCellValueFactory(new PropertyValueFactory<>("calle"));
        TableColumn<Direccion, String> colNumero = new TableColumn<>("Numero");
        colNumero.setCellValueFactory(new PropertyValueFactory<>("numero"));
        TableColumn<Direccion, String> colColonia = new TableColumn<>("Colonia");
        colColonia.setCellValueFactory(new PropertyValueFactory<>("colonia"));
        TableColumn<Direccion, String> colCiudad = new TableColumn<>("Ciudad");
        colCiudad.setCellValueFactory(new PropertyValueFactory<>("ciudad"));
        TableColumn<Direccion, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        TableColumn<Direccion, String> colPais = new TableColumn<>("Pais");
        colPais.setCellValueFactory(new PropertyValueFactory<>("pais"));
        tablaDirecciones.getColumns().addAll(colCalle,colNumero,colColonia,colCiudad,colEstado,colPais);

        botonEditar.setDisable(true);
        botonEliminar.setDisable(true);
        if(estadoActual == Estado.CARRITO){
            botonEditar.setDisable(false);
            botonEliminar.setDisable(false);
        }
    }

    public void cargarDirecciones() {
        listaDirecciones = FXCollections.observableArrayList();
        listaDirecciones.addAll(admonDireccion.obtenerDirecionPorUsuario(usuario));
        tablaDirecciones.setItems(listaDirecciones);
    }

    public void onClicAgregarDireccion(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/direcciones-cliente-agregar.fxml"));
            Parent vista = loader.load();
            DireccionesClienteAgregarController direccionesClienteAgregarController = loader.getController();
            direccionesClienteAgregarController.setUsuario(usuario);
            direccionesClienteAgregarController.setEstado(1);
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicEditar(ActionEvent actionEvent) {
        Direccion direccion = tablaDirecciones.getSelectionModel().getSelectedItem();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/direcciones-cliente-editar.fxml"));
            Parent vista = loader.load();
            DireccionesClienteEditarController direccionesClienteEditarController = loader.getController();
            direccionesClienteEditarController.setUsuario(usuario);
            direccionesClienteEditarController.setDireccion(direccion);
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicEliminar(ActionEvent actionEvent) {
        Direccion direccion = tablaDirecciones.getSelectionModel().getSelectedItem();
        admonDireccion.eliminarDireccion(direccion.getId_direccion());
        mostrar("Direccion eliminada");
        cargarDirecciones();
        botonEditar.setDisable(true);
        botonEliminar.setDisable(true);
    }

    public void clicTablaDirecciones(MouseEvent mouseEvent) {
        Direccion direccion = tablaDirecciones.getSelectionModel().getSelectedItem();
        if(direccion != null){
            this.estadoActual = Estado.ELEGIR;
            botonEditar.setDisable(false);
            botonEliminar.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonEditar.setDisable(true);
            botonEliminar.setDisable(true);
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonProveedor;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.Proveedor;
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

public class ProveedoresAdminController {
    @FXML
    private TableView<Proveedor> tablaProveedores;
    @FXML
    private Button botonEditar;
    @FXML
    private Button botonCambiar;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Proveedor> listaProveedores;
    private Estado estadoActual;
    private AdmonProveedor admonProveedor=new AdmonProveedor();

    public ProveedoresAdminController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void initialize(){
        TableColumn<Proveedor, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id_proveedor"));
        TableColumn<Proveedor, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<Proveedor, String> colContacto = new TableColumn<>("Contacto");
        colContacto.setCellValueFactory(new PropertyValueFactory<>("contacto"));
        TableColumn<Proveedor, String> colTelefono = new TableColumn<>("Telefono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        TableColumn<Proveedor, String> colCorreo = new TableColumn<>("Correo");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        TableColumn<Proveedor, Integer> colActivo = new TableColumn<>("Activo");
        colActivo.setCellValueFactory(new PropertyValueFactory<>("activo"));
        tablaProveedores.getColumns().addAll(colId,colNombre,colContacto,colTelefono,colCorreo,colActivo);

        cargarProveedores();
    }

    public void cargarProveedores(){
        listaProveedores = FXCollections.observableArrayList();
        listaProveedores.addAll(admonProveedor.obtenerProveedores());
        tablaProveedores.setItems(listaProveedores);

        this.estadoActual = Estado.NAVEGAR;

        botonEditar.setDisable(true);
        botonCambiar.setDisable(true);
        tablaProveedores.getSelectionModel().clearSelection();
    }

    public void clicTablaProveedores(MouseEvent mouseEvent) {
        Proveedor proveedor = tablaProveedores.getSelectionModel().getSelectedItem();
        if(proveedor != null){
            this.estadoActual = Estado.ELEGIR;
            botonEditar.setDisable(false);
            botonCambiar.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonEditar.setDisable(true);
            botonCambiar.setDisable(true);
        }
    }

    public void onClicAgregar(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/proveedores-admin-agregar.fxml"));
            Parent vista = loader.load();
            ProveedoresAdminAgregarController proveedoresAgregarController = loader.getController();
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
        Proveedor proveedor = tablaProveedores.getSelectionModel().getSelectedItem();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/proveedores-admin-editar.fxml"));
            Parent vista = loader.load();
            ProveedoresAdminEditarController proveedoresEditarController = loader.getController();
            proveedoresEditarController.setProveedor(proveedor);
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
        Proveedor proveedor = tablaProveedores.getSelectionModel().getSelectedItem();
        if(admonProveedor.cambiarActivoProveedor(proveedor)){
            mostrar("Se cambio el activo del proveedor correctamente");
        }else{
            mostrar("Error al cambiar el activo del proveedor");
        }
        cargarProveedores();
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

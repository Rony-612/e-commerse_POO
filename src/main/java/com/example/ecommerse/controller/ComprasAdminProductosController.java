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
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import java.util.LinkedList;

public class ComprasAdminProductosController {
    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private Button botonAgregar;
    @FXML
    private Button botonFinalizar;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Producto> listaProductos;
    private AdmonProducto admonProducto = new AdmonProducto();
    private Estado estadoActual;
    private LinkedList<Producto> productosSeleccionados= new LinkedList<>();

    public ComprasAdminProductosController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void setProductosSeleccionados(LinkedList<Producto> productosSeleccionados){
        this.productosSeleccionados = productosSeleccionados;
    }

    public void initialize(){
        TableColumn<Producto, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<Producto, String> colDescripcion = new TableColumn<>("Descripción");
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        TableColumn<Producto, String> colSku = new TableColumn<>("SKU");
        colSku.setCellValueFactory(new PropertyValueFactory<>("sku"));
        TableColumn<Producto, String> colCategoria = new TableColumn<>("Categoría");
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        TableColumn<Producto, Double> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio_unitario"));
        tablaProductos.getColumns().addAll(colNombre, colDescripcion, colSku, colCategoria, colPrecio);

    }

    public void cargarProductos(){
        listaProductos = FXCollections.observableArrayList();
        listaProductos.addAll(admonProducto.obtenerProductosActivos());
        tablaProductos.setItems(listaProductos);

        botonAgregar.setDisable(true);
        estadoActual = Estado.NAVEGAR;
        botonAgregar.setDisable(true);
        if(productosSeleccionados.isEmpty()){
            botonFinalizar.setDisable(true);
        }else{
            botonFinalizar.setDisable(false);
        }
        tablaProductos.getSelectionModel().clearSelection();
    }

    public void clicTablaProductos(MouseEvent mouseEvent) {
        Producto producto = tablaProductos.getSelectionModel().getSelectedItem();
        if(producto != null){
            this.estadoActual = Estado.ELEGIR;
            botonAgregar.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonAgregar.setDisable(true);
        }
    }

    public void onClicVolver(ActionEvent actionEvent) {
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

    public void onClicAgregar(ActionEvent actionEvent) {
        Producto producto = tablaProductos.getSelectionModel().getSelectedItem();
        for(Producto p : productosSeleccionados){
            if(p.getSku().equals(producto.getSku())){
                mostrar("El producto ya esta agregado en la compra");
                cargarProductos();
                return;
            }
        }
        productosSeleccionados.add(producto);
        mostrar("Producto agregado correctamente");
        cargarProductos();
    }

    public void onClicFinalizar(ActionEvent actionEvent) {
        if(productosSeleccionados.isEmpty()){
            mostrar("No se seleccciono ningun producto");
            cargarProductos();
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/compras-admin-agregar.fxml"));
            Parent vista = loader.load();
            ComprasAdminAgregarController comprasAdminAgregarController = loader.getController();
            comprasAdminAgregarController.setProductosSeleccionados(productosSeleccionados);
            comprasAdminAgregarController.setEstado(1);
            comprasAdminAgregarController.cargarTablas();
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

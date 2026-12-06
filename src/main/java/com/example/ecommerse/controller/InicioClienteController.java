package com.example.ecommerse.controller;


import com.example.ecommerse.admon.AdmonCarrito;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.MouseEvent;


public class InicioClienteController {
    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private Button botonAgregarCarrito;
    private Usuario usuario;
    private ObservableList<Producto> listaProductos;
    private AdmonProducto admonProducto = new AdmonProducto();
    private Estado estadoActual;
    private AdmonCarrito admonCarrito = new AdmonCarrito();

    public InicioClienteController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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

        listaProductos = FXCollections.observableArrayList();
        listaProductos.addAll(admonProducto.obtenerProductosActivos());
        tablaProductos.setItems(listaProductos);

        botonAgregarCarrito.setDisable(true);
        if(estadoActual == Estado.CARRITO){
            botonAgregarCarrito.setDisable(false);
        }
    }

    public void clicTablaProductos(javafx.scene.input.MouseEvent mouseEvent) {
        Producto producto = tablaProductos.getSelectionModel().getSelectedItem();
        if(producto != null){
            this.estadoActual = Estado.CARRITO;
            botonAgregarCarrito.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonAgregarCarrito.setDisable(true);
        }
    }

    public void onClicAgregarCarrito(ActionEvent actionEvent) {
        Producto productoSeleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (productoSeleccionado != null) {
            Integer idCarrito = admonCarrito.obtenerCarritoActivo(usuario);
            if (idCarrito == null) {
                idCarrito = admonCarrito.crearCarrito(usuario);
            }
            boolean exito = admonCarrito.agregarItem(idCarrito, productoSeleccionado, 1);
            if (exito) {
                mostrar("Producto agregado al carrito");
            } else {
                mostrar("Error al agregar producto al carrito, o el producto ya se encuntra en el carrito");
            }
            tablaProductos.getSelectionModel().clearSelection();
            botonAgregarCarrito.setDisable(true);
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

}

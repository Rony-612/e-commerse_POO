package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonInventario;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Inventario;
import com.example.ecommerse.pojos.Producto;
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

public class ProductosAdminController {
    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private Button botonEditar;
    @FXML
    private Button botonCambiar;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Producto> listaProductos;
    private Estado estadoActual;
    private AdmonProducto admonProducto=new AdmonProducto();
    private AdmonInventario admonInventario=new AdmonInventario();

    public ProductosAdminController(){
        this.estadoActual = Estado.NAVEGAR;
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
        TableColumn<Producto, Integer> colActivo = new TableColumn<>("Activo");
        colActivo.setCellValueFactory(new PropertyValueFactory<>("activo"));
        tablaProductos.getColumns().addAll(colNombre, colDescripcion, colSku, colCategoria, colPrecio, colActivo);

        cargarProductos();
    }

    public void cargarProductos(){
        listaProductos = FXCollections.observableArrayList();
        listaProductos.addAll(admonProducto.obtenerProductos());
        tablaProductos.setItems(listaProductos);

        this.estadoActual = Estado.NAVEGAR;

        botonEditar.setDisable(true);
        botonCambiar.setDisable(true);
        tablaProductos.getSelectionModel().clearSelection();
    }

    public void clicTablaProductos(MouseEvent mouseEvent) {
        Producto producto = tablaProductos.getSelectionModel().getSelectedItem();
        if(producto != null){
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/productos-admin-agregar.fxml"));
            Parent vista = loader.load();
            ProductosAdminAgregarController productosAgregarController = loader.getController();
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
        Producto producto = tablaProductos.getSelectionModel().getSelectedItem();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/productos-admin-editar.fxml"));
            Parent vista = loader.load();
            ProductosAdminEditarController productosEditarController = loader.getController();
            productosEditarController.setProducto(producto);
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
        Producto producto = tablaProductos.getSelectionModel().getSelectedItem();
        if(producto.getActivo()==2){
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/productos-admin-cambiar.fxml"));
                Parent vista = loader.load();
                ProductosAdminCambiarController productosCambiarController = loader.getController();
                productosCambiarController.setProducto(producto);
                panePequeno.getChildren().setAll(vista);
                AnchorPane.setTopAnchor(vista, 0.0);
                AnchorPane.setBottomAnchor(vista, 0.0);
                AnchorPane.setLeftAnchor(vista, 0.0);
                AnchorPane.setRightAnchor(vista, 0.0);
            }catch (Exception ex){
                System.err.println(ex);
            }
        }else{
            if(admonProducto.cambiarActivoProducto(producto)){
                if(admonInventario.eliminarInventario(producto.getId_producto())){
                    mostrar("Se cambio el activo del producto y se elimino su inventario");
                }else{
                    mostrar("No se pudo cambiar el activo del producto");
                    admonProducto.cambiarActivoProducto(producto);
                }
            }else{
                mostrar("No se puedo cambiar el activo del producto");
            }
        }
        cargarProductos();
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

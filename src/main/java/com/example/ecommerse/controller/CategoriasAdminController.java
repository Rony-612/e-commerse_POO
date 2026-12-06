package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCategoria;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class CategoriasAdminController {
    @FXML
    private TableView<Categoria> tablaCategorias;
    @FXML
    private Button botonEditar;
    @FXML
    private Button botonEliminar;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Categoria> listaCategorias;
    private Estado estadoActual;
    private AdmonCategoria admonCategoria=new AdmonCategoria();
    private AdmonProducto admonProducto=new AdmonProducto();

    public CategoriasAdminController() {
        this.estadoActual = Estado.NAVEGAR;
    }

    public void initialize(){
        TableColumn<Categoria, Integer> colID = new TableColumn<>("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("Id_categoria"));
        TableColumn<Categoria, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<Categoria, String> colDescripcion = new TableColumn<>("Descripcion");
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        tablaCategorias.getColumns().addAll(colID, colNombre, colDescripcion);

        cargarCategorias();
    }

    public void cargarCategorias(){
        listaCategorias = FXCollections.observableArrayList();
        listaCategorias.addAll(admonCategoria.obtenerCategorias());
        tablaCategorias.setItems(listaCategorias);

        this.estadoActual = Estado.NAVEGAR;

        botonEditar.setDisable(true);
        botonEliminar.setDisable(true);
        tablaCategorias.getSelectionModel().clearSelection();
    }

    public void clicTablaCategorias(MouseEvent mouseEvent) {
        Categoria categoria = tablaCategorias.getSelectionModel().getSelectedItem();
        if(categoria != null){
            this.estadoActual = Estado.ELEGIR;
            botonEditar.setDisable(false);
            botonEliminar.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonEditar.setDisable(true);
            botonEliminar.setDisable(true);
        }
    }

    public void onClicEditar(ActionEvent actionEvent) {
        Categoria categoria = tablaCategorias.getSelectionModel().getSelectedItem();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/categorias-admin-editar.fxml"));
            Parent vista = loader.load();
            CategoriasAdminEditarController categoriasEditarController = loader.getController();
            categoriasEditarController.setcategoria(categoria);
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
        Categoria categoria = tablaCategorias.getSelectionModel().getSelectedItem();
        if(admonCategoria.eliminarCategoria(categoria)){
            if(admonProducto.eliminarProductosPorCategoria(categoria.getId_categoria())){
                mostrar("Categoria y productos de esa categoria eliminados correctamente");
            }else{
                mostrar("Error al eliminar productos de la categoria");
            }
        }else{
            mostrar("No se pudo eliminar la categoria. Intentelo de neuvo mas tarde");
        }
        cargarCategorias();
    }

    public void onClicAgregar(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/categorias-admin-agregar.fxml"));
            Parent vista = loader.load();
            CategoriasAdminAgregarController categoriasAgregarController = loader.getController();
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

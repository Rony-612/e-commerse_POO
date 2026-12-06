package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCategoria;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class CategoriasClienteController {
    @FXML
    private TableView<Categoria> tablaCategorias;
    private Usuario usuario;
    private ObservableList<Categoria> listaCategorias;
    private AdmonCategoria admonCategoria = new AdmonCategoria();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void initialize(){
        TableColumn<Categoria, Integer> colID = new TableColumn<>("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("id_categoria"));
        TableColumn<Categoria, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<Categoria, String> colDescripcion = new TableColumn<>("Descripcion");
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        tablaCategorias.getColumns().addAll(colID, colNombre, colDescripcion);

        listaCategorias = FXCollections.observableArrayList();
        listaCategorias.addAll(admonCategoria.obtenerCategorias());
        tablaCategorias.setItems(listaCategorias);

    }
}

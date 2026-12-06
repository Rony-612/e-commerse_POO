package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonInventario;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Inventario;
import com.example.ecommerse.pojos.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class InventariosAdminController {
    @FXML
    private TableView<Inventario> tablaInventarios;
    @FXML
    private Button botonInformacion;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Inventario> listaInventarios;
    private Estado estadoActual;
    private AdmonInventario admonInventario=new AdmonInventario();

    public InventariosAdminController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void initialize(){
        TableColumn<Inventario, Integer> colIdInventario = new TableColumn<>("ID");
        colIdInventario.setCellValueFactory(new PropertyValueFactory<>("id_inventario"));
        TableColumn<Inventario, String> colProducto = new TableColumn<>("Producto");
        colProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));
        TableColumn<Inventario, Integer> colStockActual = new TableColumn<>("Stock actual");
        colStockActual.setCellValueFactory(new PropertyValueFactory<>("stock_actual"));
        TableColumn<Inventario, Integer> colStockMinimo = new TableColumn<>("Stock minimo");
        colStockMinimo.setCellValueFactory(new PropertyValueFactory<>("stock_minimo"));
        TableColumn<Inventario, Integer> colPuntoReorden = new TableColumn<>("Punto reorden");
        colPuntoReorden.setCellValueFactory(new PropertyValueFactory<>("punto_reorden"));
        tablaInventarios.getColumns().addAll(colIdInventario,colProducto,colStockActual,colStockMinimo, colPuntoReorden);

        cargarInventarios();
    }

    public void cargarInventarios(){
        listaInventarios = FXCollections.observableArrayList();
        listaInventarios.addAll(admonInventario.obtenerInventarios());
        tablaInventarios.setItems(listaInventarios);

        this.estadoActual = Estado.NAVEGAR;

        botonInformacion.setDisable(true);
        tablaInventarios.getSelectionModel().clearSelection();
    }

    public void clicTablaInventarios(MouseEvent mouseEvent) {
        Inventario inventario = tablaInventarios.getSelectionModel().getSelectedItem();
        if(inventario != null){
            this.estadoActual = Estado.ELEGIR;
            botonInformacion.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonInformacion.setDisable(true);
        }
    }

    public void onClicInformacion(ActionEvent actionEvent) {
        Inventario inventario = tablaInventarios.getSelectionModel().getSelectedItem();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/inventarios-admin-informacion.fxml"));
            Parent vista = loader.load();
            InventariosAdminInformacionController inventariosAdmininformacionController = loader.getController();
            inventariosAdmininformacionController.setInventario(inventario);
            inventariosAdmininformacionController.cargarMovimientos();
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

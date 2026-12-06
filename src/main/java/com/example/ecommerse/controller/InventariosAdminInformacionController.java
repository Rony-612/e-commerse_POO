package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonInventario;
import com.example.ecommerse.admon.AdmonMovInventario;
import com.example.ecommerse.pojos.Inventario;
import com.example.ecommerse.pojos.MovInventario;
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
import javafx.scene.layout.AnchorPane;

public class InventariosAdminInformacionController {
    @FXML
    private TableView<MovInventario> tablaMovimientos;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<MovInventario> listaMovimientos;
    private Estado estadoActual;
    private AdmonInventario admonInventario=new AdmonInventario();
    private AdmonMovInventario admonMovInventario=new AdmonMovInventario();
    private Inventario inventario;

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    public void initialize(){
        TableColumn<MovInventario, Integer> colIdMovimiento = new TableColumn<>("ID");
        colIdMovimiento.setCellValueFactory(new PropertyValueFactory<>("id_movimiento"));
        TableColumn<MovInventario, Integer> colProducto = new TableColumn<>("Producto");
        colProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));
        TableColumn<MovInventario, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        TableColumn<MovInventario, Integer> colCantidad = new TableColumn<>("Cantidad");
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        TableColumn<MovInventario, String > colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha_movimiento"));
        TableColumn<MovInventario, String> colReferencia = new TableColumn<>("Referencia");
        colReferencia.setCellValueFactory(new PropertyValueFactory<>("referencia"));
        tablaMovimientos.getColumns().addAll(colIdMovimiento,colProducto,colTipo,colCantidad,colFecha,colReferencia);
    }

    public void cargarMovimientos(){
        listaMovimientos = FXCollections.observableArrayList();
        listaMovimientos.addAll(admonMovInventario.obtenerMovimientos(inventario));
        tablaMovimientos.setItems(listaMovimientos);

        this.estadoActual = Estado.NAVEGAR;
    }

    public void onClicVolver(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/inventarios-admin.fxml"));
            Parent vista = loader.load();
            InventariosAdminController inventariosAdminController = loader.getController();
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

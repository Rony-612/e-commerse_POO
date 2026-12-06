package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.admon.AdmonRecoAbasto;
import com.example.ecommerse.pojos.Producto;
import com.example.ecommerse.pojos.ProductoCompra;
import com.example.ecommerse.pojos.RecoAbasto;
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

public class RecomendacionesAdminController {
    @FXML
    private TableView<RecoAbasto> tablaRecomendaciones;
    @FXML
    private Button botonComprar;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<RecoAbasto> listaRecomendaciones;
    private Estado estadoActual;
    private AdmonRecoAbasto admonRecoAbasto=new AdmonRecoAbasto();

    public RecomendacionesAdminController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void initialize(){
        TableColumn<RecoAbasto, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id_recomendacion"));
        TableColumn<RecoAbasto, String> colProducto = new TableColumn<>("Producto");
        colProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));
        TableColumn<RecoAbasto, String> colFecha = new TableColumn<>("Fecha recomendacion");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha_recomendacion"));
        TableColumn<RecoAbasto, Integer> colStock = new TableColumn<>("Stock actual");
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock_actual"));
        TableColumn<RecoAbasto, Integer> colDemanda = new TableColumn<>("Demanda esperada");
        colDemanda.setCellValueFactory(new PropertyValueFactory<>("demanda_esperada"));
        TableColumn<RecoAbasto, Integer> colCantidad = new TableColumn<>("Cantidad sugerida");
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad_sugerida"));
        TableColumn<RecoAbasto, String> colMotivo = new TableColumn<>("Motivo");
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        TableColumn<RecoAbasto, Integer> colAtendida = new TableColumn<>("Atendida");
        colAtendida.setCellValueFactory(new PropertyValueFactory<>("atendida"));
        tablaRecomendaciones.getColumns().addAll(colId, colProducto, colFecha, colStock, colDemanda, colCantidad, colMotivo, colAtendida);

        cargarRecomendaciones();
    }

    public void cargarRecomendaciones(){
        listaRecomendaciones = FXCollections.observableArrayList();
        listaRecomendaciones.addAll(admonRecoAbasto.obtenerRecomendaciones());
        tablaRecomendaciones.setItems(listaRecomendaciones);

        this.estadoActual = Estado.NAVEGAR;

        botonComprar.setDisable(true);
        tablaRecomendaciones.getSelectionModel().clearSelection();
    }

    public void clicTablaRecomendaciones(MouseEvent mouseEvent) {
        RecoAbasto recomendacion= tablaRecomendaciones.getSelectionModel().getSelectedItem();
        if(recomendacion != null){
            this.estadoActual = Estado.ELEGIR;
            if(recomendacion.getAtendida()==0){
                botonComprar.setDisable(false);
            }else{
                botonComprar.setDisable(true);
            }
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonComprar.setDisable(true);
        }
    }

    public void onClicActualizar(ActionEvent actionEvent) {
        admonRecoAbasto.generarRecomendaciones();
        mostrar("Recomendaciones generadas correctamente");
        cargarRecomendaciones();
    }

    public void onClicComprar(ActionEvent actionEvent) {
        RecoAbasto recomendacion= tablaRecomendaciones.getSelectionModel().getSelectedItem();
        Producto producto=recomendacion.getProducto();
        ProductoCompra productoCompra=new ProductoCompra(producto);
        productoCompra.setCantidad(recomendacion.getCantidad_sugerida());
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/compras-admin-agregar.fxml"));
            Parent vista = loader.load();
            ComprasAdminAgregarController comprasAdminAgregarController = loader.getController();
            comprasAdminAgregarController.setProductoCompra(productoCompra,recomendacion);
            comprasAdminAgregarController.setEstado(2);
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

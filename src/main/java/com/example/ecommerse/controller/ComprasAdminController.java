package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCompra;
import com.example.ecommerse.admon.AdmonDetCompra;
import com.example.ecommerse.pojos.*;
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

public class ComprasAdminController {
    @FXML
    private TableView<Compra> tablaCompras;
    @FXML
    private Button botonCancelar;
    @FXML
    private Button botonInformacion;
    @FXML
    private Button botonRecibir;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Compra> listaCompras;
    private Estado estadoActual;
    private AdmonCompra admonCompra=new AdmonCompra();
    private AdmonDetCompra admonDetCompra=new AdmonDetCompra();

    public ComprasAdminController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void initialize(){
        TableColumn<Compra, Integer> colIdCompra = new TableColumn<>("ID");
        colIdCompra.setCellValueFactory(new PropertyValueFactory<>("id_compra"));
        TableColumn<Compra, String> colProveedor = new TableColumn<>("Proveedor");
        colProveedor.setCellValueFactory(new PropertyValueFactory<>("proveedor"));
        TableColumn<Compra, String> colFecha = new TableColumn<>("Fecha compra");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha_compra"));
        TableColumn<Compra, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        TableColumn<Compra, Double> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        tablaCompras.getColumns().addAll(colIdCompra, colProveedor, colFecha, colEstado, colTotal);

        cargarCompras();
    }

    public void cargarCompras(){
        listaCompras = FXCollections.observableArrayList();
        listaCompras.addAll(admonCompra.obtenerCompras());
        tablaCompras.setItems(listaCompras);

        this.estadoActual = Estado.NAVEGAR;

        botonCancelar.setDisable(true);
        botonRecibir.setDisable(true);
        botonInformacion.setDisable(true);
        tablaCompras.getSelectionModel().clearSelection();
    }

    public void clicTablaCompras(MouseEvent mouseEvent) {
        Compra compra = tablaCompras.getSelectionModel().getSelectedItem();
        if(compra != null){
            this.estadoActual = Estado.ELEGIR;
            botonInformacion.setDisable(false);
            if(compra.getEstado().equals("PENDIENTE")){
                botonRecibir.setDisable(false);
                botonCancelar.setDisable(false);
            }else {
                botonRecibir.setDisable(true);
                botonCancelar.setDisable(true);
            }
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonInformacion.setDisable(true);
            botonCancelar.setDisable(true);
            botonRecibir.setDisable(true);
        }
    }

    public void onClicAgregar(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/compras-admin-productos.fxml"));
            Parent vista = loader.load();
            ComprasAdminProductosController comprasAdminProductosController = loader.getController();
            comprasAdminProductosController.cargarProductos();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicInformacion(ActionEvent actionEvent) {
        Compra compra = tablaCompras.getSelectionModel().getSelectedItem();
        if(compra != null){
            ObservableList<DetCompra> detalles = FXCollections.observableArrayList();
            detalles.addAll(admonDetCompra.obtenerDetallesPorCompra(compra));
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Productos de la compra " + compra.getId_compra());
            StringBuilder sb = new StringBuilder();
            for (DetCompra det : detalles) {
                sb.append(det.getProducto().getNombre()).append(" - Cantidad: ").append(det.getCantidad()).append(" - Precio: ").append(det.getCosto_unitario()).append("\n");
            }
            sb.append("\nTotal: ").append(compra.getTotal());
            alert.setContentText(sb.toString());
            alert.showAndWait();
            cargarCompras();
        }
    }

    public void onClicRecibir(ActionEvent actionEvent) {
        Compra compra = tablaCompras.getSelectionModel().getSelectedItem();
        if(admonCompra.recibirCompra(compra)){
            mostrar("Compra recibida correctamnte. Se aumnento el stock en los inventarios");
            cargarCompras();
        }else{
            mostrar("Error al recibir la compra. Intentelo mas tarde.");
        }
    }

    public void onClicCancelar(ActionEvent actionEvent) {
        Compra compra = tablaCompras.getSelectionModel().getSelectedItem();
        if(admonCompra.cancelarCompra(compra.getId_compra())){
            mostrar("Compra cancelada");
            cargarCompras();
        }else{
            mostrar("Error al cancelar la compra. Intentelo mas tarde.");
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

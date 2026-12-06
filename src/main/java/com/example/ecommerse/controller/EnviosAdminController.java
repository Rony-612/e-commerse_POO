package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonEnvio;
import com.example.ecommerse.admon.AdmonPedido;
import com.example.ecommerse.admon.AdmonPedidoItem;
import com.example.ecommerse.pojos.DetPedido;
import com.example.ecommerse.pojos.Envio;
import com.example.ecommerse.pojos.Pedido;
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
import javafx.scene.input.MouseEvent;

import java.time.LocalDateTime;

public class EnviosAdminController {
    @FXML
    private TableView<Envio> tablaEnvios;
    @FXML
    private Button botonEnviar;
    @FXML
    private Button botonEntregar;
    @FXML
    private Button botonInformacion;
    private ObservableList<Envio> listaEnvios;
    private Estado estadoActual;
    private AdmonEnvio admonEnvio=new AdmonEnvio();
    private AdmonPedido admonPedido=new AdmonPedido();
    private AdmonPedidoItem admonPedidoItem=new AdmonPedidoItem();


    public void initialize() {
        TableColumn<Envio, Integer> colIdEnvio = new TableColumn<>("ID Envio");
        colIdEnvio.setCellValueFactory(new PropertyValueFactory<>("id_envio"));
        TableColumn<Envio, Integer> colIdPedido = new TableColumn<>("ID Pedido");
        colIdPedido.setCellValueFactory(new PropertyValueFactory<>("id_pedido"));
        TableColumn<Envio, Integer> colIdDireccion = new TableColumn<>("ID Direccion");
        colIdDireccion.setCellValueFactory(new PropertyValueFactory<>("id_direccion"));
        TableColumn<Envio, String> colGuia = new TableColumn<>("Guia");
        colGuia.setCellValueFactory(new PropertyValueFactory<>("guia"));
        TableColumn<Envio, String> colFechaEnvio = new TableColumn<>("Fecha de envio");
        colFechaEnvio.setCellValueFactory(new PropertyValueFactory<>("fecha_envio"));
        TableColumn<Envio, String> colFechaEntrega = new TableColumn<>("Fecha de entrega");
        colFechaEntrega.setCellValueFactory(new PropertyValueFactory<>("fecha_entrega"));
        TableColumn<Envio, String> colTransportista = new TableColumn<>("Transportista");
        colTransportista.setCellValueFactory(new PropertyValueFactory<>("transportista"));
        tablaEnvios.getColumns().addAll(colIdEnvio, colIdPedido, colIdDireccion, colGuia, colFechaEnvio, colFechaEntrega, colTransportista);

        cargarEnvios();

        botonEnviar.setDisable(true);
        botonEntregar.setDisable(true);
        botonInformacion.setDisable(true);
        if(estadoActual == Estado.INFORMACION){
            botonEnviar.setDisable(false);
            botonEntregar.setDisable(false);
            botonInformacion.setDisable(false);
        }
    }

    public void cargarEnvios() {
        this.estadoActual=Estado.NAVEGAR;
        listaEnvios = FXCollections.observableArrayList();
        listaEnvios.addAll(admonEnvio.obtenerEnvios());
        tablaEnvios.setItems(listaEnvios);
        tablaEnvios.getSelectionModel().clearSelection();
        botonEnviar.setDisable(true);
        botonEntregar.setDisable(true);
        botonInformacion.setDisable(true);
    }

    public void clicTablaEnvios(MouseEvent mouseEvent) {
        Envio envio = tablaEnvios.getSelectionModel().getSelectedItem();
        if(envio != null){
            this.estadoActual = Estado.ELEGIR;
            botonInformacion.setDisable(false);
            if(envio.getFecha_envio()==null){
                botonEnviar.setDisable(false);
                botonEntregar.setDisable(true);
            }else if(envio.getFecha_entrega()==null){
                botonEntregar.setDisable(false);
                botonEnviar.setDisable(true);
            }else{
                botonEnviar.setDisable(true);
                botonEntregar.setDisable(true);
            }
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonEnviar.setDisable(true);
            botonEntregar.setDisable(true);
            botonInformacion.setDisable(true);
        }
    }

    public void onClicInformacion(ActionEvent actionEvent) {
        Envio envio = tablaEnvios.getSelectionModel().getSelectedItem();
        Pedido pedido=admonPedido.obtenerPedidoPorId(envio.getId_pedido());
        if (pedido != null) {
            ObservableList<DetPedido> items = FXCollections.observableArrayList();
            items.addAll(admonPedidoItem.obtenerItemsPorPedido(pedido));

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Productos del pedido " + pedido.getId_pedido());
            StringBuilder sb = new StringBuilder();
            for (DetPedido item : items) {
                sb.append(item.getProducto().getNombre()).append(" - Cantidad: ").append(item.getCantidad()).append(" - Precio: ").append(item.getPrecio_unitario()).append("\n");
            }
            sb.append("\nTotal: ").append(pedido.getTotal());
            alert.setContentText(sb.toString());
            alert.showAndWait();
            cargarEnvios();
        }
    }

    public void onClicEntregar(ActionEvent actionEvent) {
        Envio envio = tablaEnvios.getSelectionModel().getSelectedItem();
        LocalDateTime fechaEntrega = LocalDateTime.now();
        if(admonEnvio.editarFechaEntrega(envio.getId_envio(), fechaEntrega)){
            Pedido pedido = envio.getPedido();
            admonPedido.editarEstadoPedido("COMPLETADO", pedido);
            mostrar("El envío ha sido marcado como completado.");
            cargarEnvios();
        } else {
            mostrar("No se pudo actualizar el envío.");
        }
    }

    public void onClicEnviar(ActionEvent actionEvent) {
        Envio envio = tablaEnvios.getSelectionModel().getSelectedItem();
        LocalDateTime fechaEnvio = LocalDateTime.now();
        if(admonEnvio.editarFechaEnvio(envio.getId_envio(), fechaEnvio)){
            Pedido pedido = envio.getPedido();
            admonPedido.editarEstadoPedido("ENVIADO", pedido);
            mostrar("El envío ha sido marcado como enviado.");
            cargarEnvios();
        } else {
            mostrar("No se pudo actualizar el envío.");
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

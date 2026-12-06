package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonEnvio;
import com.example.ecommerse.pojos.Envio;
import com.example.ecommerse.pojos.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class EnviosClienteController {
    @FXML
    private TableView<Envio> tablaEnvios;
    private ObservableList<Envio> listaEnvios;
    private Usuario usuario;
    private AdmonEnvio admonEnvio=new AdmonEnvio();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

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
    }

    public void cargarEnvios() {
        listaEnvios = FXCollections.observableArrayList();
        listaEnvios.addAll(admonEnvio.obtenerEnviosPorUsuario(usuario));
        tablaEnvios.setItems(listaEnvios);
    }

}

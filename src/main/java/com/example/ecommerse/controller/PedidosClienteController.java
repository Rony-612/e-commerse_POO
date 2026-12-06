package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonPedido;
import com.example.ecommerse.admon.AdmonPedidoItem;
import com.example.ecommerse.pojos.DetPedido;
import com.example.ecommerse.pojos.Pedido;
import com.example.ecommerse.pojos.Usuario;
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

import java.util.Objects;

public class PedidosClienteController {
    @FXML
    private TableView<Pedido> tablaPedidos;
    @FXML
    private Button botonInformacion;
    @FXML
    private Button botonPagar;
    @FXML
    private AnchorPane panePequeno;
    private Usuario usuario;
    private ObservableList<Pedido> listaPedidos;
    private AdmonPedido admonPedido = new AdmonPedido();
    private AdmonPedidoItem admonPedidoItem = new AdmonPedidoItem();
    private Estado estadoActual;

    public PedidosClienteController() {
        this.estadoActual = Estado.NAVEGAR;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void initialize() {
        TableColumn<Pedido, Integer> colId = new TableColumn<>("ID Pedido");
        colId.setCellValueFactory(new PropertyValueFactory<>("id_pedido"));
        TableColumn<Pedido, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha_pedido"));
        TableColumn<Pedido, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        TableColumn<Pedido, Double> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        tablaPedidos.getColumns().addAll(colId, colFecha, colEstado, colTotal);


        botonInformacion.setDisable(true);
        botonPagar.setDisable(true);
        if(estadoActual == Estado.INFORMACION){
            botonInformacion.setDisable(false);
            botonPagar.setDisable(false);
        }
    }

    public void cargarPedidos() {
        listaPedidos = FXCollections.observableArrayList();
        listaPedidos.addAll(admonPedido.obtenerPedidosPorUsuario(usuario));
        tablaPedidos.setItems(listaPedidos);
    }

    public void onClicInformacion(ActionEvent actionEvent) {
        Pedido pedidoSeleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (pedidoSeleccionado != null) {
            ObservableList<DetPedido> items = FXCollections.observableArrayList();
            items.addAll(admonPedidoItem.obtenerItemsPorPedido(pedidoSeleccionado));

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Productos del pedido " + pedidoSeleccionado.getId_pedido());
            StringBuilder sb = new StringBuilder();
            double total = 0;
            for (DetPedido item : items) {
                double x = item.getCantidad() * item.getPrecio_unitario();
                total += x;
                sb.append(item.getProducto().getNombre()).append(" - Cantidad: ").append(item.getCantidad()).append(" - Precio: ").append(item.getPrecio_unitario()).append("\n");
            }
            sb.append("\nTotal: ").append(total);
            alert.setContentText(sb.toString());
            alert.showAndWait();
        }
    }


    public void clicTablaPedidos(MouseEvent mouseEvent) {
        Pedido pedido = tablaPedidos.getSelectionModel().getSelectedItem();
        if(pedido != null){
            this.estadoActual = Estado.INFORMACION;
            botonInformacion.setDisable(false);
            botonPagar.setDisable(false);
            if(pedido.getEstado().equals("NUEVO")){
                botonPagar.setDisable(false);
            }else{
                botonPagar.setDisable(true);
            }
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonInformacion.setDisable(true);
            botonPagar.setDisable(true);
        }
    }

    public void onClicPagar(ActionEvent actionEvent) {
        Pedido pedido = tablaPedidos.getSelectionModel().getSelectedItem();
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/carrito-cliente-pago.fxml"));
            Parent vista = loader.load();
            CarritoClientePagoController carritoClientePagoController = loader.getController();
            carritoClientePagoController.setUsuario(usuario);
            carritoClientePagoController.setPedido(pedido);
            carritoClientePagoController.cargarDirecciones();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}

package com.example.ecommerse.controller;

import com.example.ecommerse.admon.*;
import com.example.ecommerse.pojos.*;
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

import java.time.LocalDateTime;
import java.util.LinkedList;

public class CarritoClientePagoController {
    @FXML
    private AnchorPane panePequeno;
    @FXML
    private Label labelMonto;
    @FXML
    private ChoiceBox<String> choiceMetodo;
    @FXML
    private TableView<Direccion> tablaDirecciones;
    @FXML
    private Button botonPagar;
    private Estado estadoActual;
    private ObservableList<Direccion> listaDirecciones;
    private Usuario usuario;
    public Pedido pedido;
    private AdmonDireccion admonDireccion = new AdmonDireccion();
    private AdmonPago admonPago = new AdmonPago();
    private AdmonPedido admonPedido = new AdmonPedido();
    private AdmonPedidoItem admonPedidoItem = new AdmonPedidoItem();
    private AdmonInventario admonInventario = new AdmonInventario();
    private AdmonMovInventario admonMovInventario = new AdmonMovInventario();
    private AdmonEnvio admonEnvio = new AdmonEnvio();

    public CarritoClientePagoController(){
        this.estadoActual = Estado.NAVEGAR;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
        String monto=String.valueOf(pedido.getTotal());
        labelMonto.setText(monto);
        choiceMetodo.getItems().add("TARJETA");
        choiceMetodo.getItems().add("TRANSFERENCIA");
        choiceMetodo.getItems().add("EFECTIVO");
    }

    public void initialize() {
        TableColumn<Direccion, String> colCalle = new TableColumn<>("Calle");
        colCalle.setCellValueFactory(new PropertyValueFactory<>("calle"));
        TableColumn<Direccion, String> colNumero = new TableColumn<>("Numero");
        colNumero.setCellValueFactory(new PropertyValueFactory<>("numero"));
        TableColumn<Direccion, String> colColonia = new TableColumn<>("Colonia");
        colColonia.setCellValueFactory(new PropertyValueFactory<>("colonia"));
        TableColumn<Direccion, String> colCiudad = new TableColumn<>("Ciudad");
        colCiudad.setCellValueFactory(new PropertyValueFactory<>("ciudad"));
        TableColumn<Direccion, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        TableColumn<Direccion, String> colPais = new TableColumn<>("Pais");
        colPais.setCellValueFactory(new PropertyValueFactory<>("pais"));
        tablaDirecciones.getColumns().addAll(colCalle,colNumero,colColonia,colCiudad,colEstado,colPais);

        botonPagar.setDisable(true);
        if(estadoActual == Estado.PAGAR){
            botonPagar.setDisable(false);
        }
    }

    public void cargarDirecciones() {
        listaDirecciones = FXCollections.observableArrayList();
        listaDirecciones.addAll(admonDireccion.obtenerDirecionPorUsuario(usuario));
        tablaDirecciones.setItems(listaDirecciones);
    }

    public void clicTablaDirecciones(MouseEvent mouseEvent) {
        Direccion direccion = tablaDirecciones.getSelectionModel().getSelectedItem();
        if(direccion != null){
            this.estadoActual = Estado.PAGAR;
            botonPagar.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonPagar.setDisable(true);
        }
    }

    public void onClicPagar(ActionEvent actionEvent) {
        if (choiceMetodo.getValue() == null || choiceMetodo.getValue().isEmpty()) {
            mostrar("Seleccione un método de pago.");
            return;
        }
        Direccion direccionSeleccionada = tablaDirecciones.getSelectionModel().getSelectedItem();
        if(direccionSeleccionada != null){
            LinkedList<DetPedido> items = admonPedidoItem.obtenerItemsPorPedido(pedido);
            for (DetPedido item : items) {
                Inventario inv = admonInventario.obtenerInventarioPorProducto(item.getProducto().getId_producto());
                if (inv.getStock_actual() < item.getCantidad()) {
                    mostrar(String.format("No hay suficiente stock para el producto: '%s'",item.getProducto().getNombre()));
                    return;
                }
            }
            LocalDateTime fechaPago = LocalDateTime.now();
            Pago pago = new Pago(pedido,choiceMetodo.getValue(), pedido.getTotal(), fechaPago,"PENDIENTE",String.format("%d%f",pedido.getId_pedido(),pedido.getTotal()));
            if(admonPago.agregarPago(pago)){
                Integer idPago=admonPago.obtenerIdPago(pedido.getId_pedido(),fechaPago);
                if(admonPago.editarEstadoPago("APROBADO",idPago)){
                    admonPedido.editarEstadoPedido("PAGADO",pedido);
                    for (DetPedido item : items) {
                        admonInventario.descontarStock(item.getProducto().getId_producto(), item.getCantidad());
                        LocalDateTime fechaMovimiento = LocalDateTime.now();
                        admonMovInventario.agregarMovimiento(item.getProducto().getId_producto(), "SALIDA", item.getCantidad(),fechaMovimiento, String.format("Venta Pedido #%d", pedido.getId_pedido()));
                    }
                    Envio envio = new Envio(pedido, direccionSeleccionada, String.format("G%d%d",pedido.getId_pedido(),direccionSeleccionada.getId_direccion()), null, null, "Estafeta");
                    if(!admonEnvio.agregarEnvio(envio)){
                        mostrar("El pago se realizó pero no se pudo generar el envío.");
                        return;
                    }
                    mostrar("Compra exitosa. Su envio se generara en breve");
                }
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/inicio-cliente.fxml"));
                    Parent vista = loader.load();
                    InicioClienteController inicioController = loader.getController();
                    inicioController.setUsuario(usuario);
                    panePequeno.getChildren().setAll(vista);
                    AnchorPane.setTopAnchor(vista, 0.0);
                    AnchorPane.setBottomAnchor(vista, 0.0);
                    AnchorPane.setLeftAnchor(vista, 0.0);
                    AnchorPane.setRightAnchor(vista, 0.0);
                }catch (Exception ex){
                    System.err.println(ex);
                }
            }else{
                mostrar("Error al agregar pago. Intentelo mas tarde.");
            }
        }
    }

    public void onClicAgregarDireccion(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/direcciones-cliente-agregar.fxml"));
            Parent vista = loader.load();
            DireccionesClienteAgregarController direccionesClienteAgregarController = loader.getController();
            direccionesClienteAgregarController.setUsuario(usuario);
            direccionesClienteAgregarController.setPedido(pedido);
            direccionesClienteAgregarController.setEstado(2);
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

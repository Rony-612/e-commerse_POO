package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCarrito;
import com.example.ecommerse.admon.AdmonCarritoItem;
import com.example.ecommerse.admon.AdmonPedido;
import com.example.ecommerse.admon.AdmonPedidoItem;
import com.example.ecommerse.pojos.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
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
import javafx.util.Callback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.LinkedList;


public class CarritoClienteController {
    @FXML
    private AnchorPane panePequeno;
    @FXML
    private TableView<CarritoItem> tablaCarrito;
    @FXML
    private Button botonEliminar;
    private ObservableList<CarritoItem> listaCarrito;
    private Usuario usuario;
    private AdmonCarritoItem admonCarritoItem=new AdmonCarritoItem();
    private AdmonPedido admonPedido=new AdmonPedido();
    private AdmonPedidoItem admonPedidoItem=new AdmonPedidoItem();
    private AdmonCarrito admonCarrito=new AdmonCarrito();
    private Logger logger = LoggerFactory.getLogger(CarritoClienteController.class);
    private Estado estadoActual;

    public CarritoClienteController() {
        this.estadoActual=Estado.NAVEGAR;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void initialize(){
        TableColumn<CarritoItem, String> colProducto = new TableColumn<>("Producto");
        colProducto.setCellValueFactory(new PropertyValueFactory<>("nombre_producto"));
        TableColumn<CarritoItem, Integer> colCantidad = new TableColumn<>("Cantidad");
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colCantidad.setCellFactory(new Callback<TableColumn<CarritoItem, Integer>, TableCell<CarritoItem, Integer>>() {
            @Override
            public TableCell<CarritoItem, Integer> call(TableColumn<CarritoItem, Integer> param) {
                return new TableCell<CarritoItem, Integer>() {
                    private Spinner<Integer> spinner;
                    private javafx.beans.value.ChangeListener<Integer> changeListener;
                    @Override
                    protected void updateItem(Integer item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            if (spinner != null && changeListener != null) {
                                spinner.valueProperty().removeListener(changeListener);
                                changeListener = null;
                            }
                            setGraphic(null);
                            return;
                        }
                        int index = getIndex();
                        if (index < 0 || index >= getTableView().getItems().size()) {
                            setGraphic(null);
                            return;
                        }

                        final CarritoItem carritoItem = getTableView().getItems().get(index);
                        if (spinner == null) {
                            spinner = new Spinner<>();
                            spinner.setEditable(true);
                            spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
                        }
                        if (changeListener != null) {
                            spinner.valueProperty().removeListener(changeListener);
                            changeListener = null;
                        }

                        Integer cantidadActual = carritoItem.getCantidad();
                        if (cantidadActual == null || cantidadActual < 1) {
                            cantidadActual = 1; // fallback seguro
                        }
                        spinner.getValueFactory().setValue(cantidadActual);
                        changeListener = new javafx.beans.value.ChangeListener<Integer>() {
                            @Override
                            public void changed(javafx.beans.value.ObservableValue<? extends Integer> observable, Integer oldValue, Integer newValue) {
                                if (newValue == null) return;
                                if (oldValue != null && oldValue.equals(newValue)) return;
                                carritoItem.setCantidad(newValue);
                                admonCarritoItem.actualizarCantidadItem(carritoItem);
                            }
                        };
                        spinner.valueProperty().addListener(changeListener);
                        setGraphic(spinner);
                    }
                };
            }
        });
        TableColumn<CarritoItem, Double> colPrecioUnitario = new TableColumn<>("Precio unitario");
        colPrecioUnitario.setCellValueFactory(new PropertyValueFactory<>("precio_unitario"));
        tablaCarrito.getColumns().addAll(colProducto, colCantidad, colPrecioUnitario);
        botonEliminar.setDisable(true);
        if(estadoActual == Estado.CARRITO){
            botonEliminar.setDisable(false);
        }
    }

    public void cargarItems() {
        listaCarrito = FXCollections.observableArrayList();
        listaCarrito.addAll(admonCarritoItem.obtenerItemsCarrito(usuario));
        tablaCarrito.setItems(listaCarrito);
    }

    public void onClicComprar(ActionEvent actionEvent) {
        LinkedList<CarritoItem> carritoItems = admonCarritoItem.obtenerItemsCarrito(usuario);
        if (carritoItems.isEmpty()) {
            mostrar("No hay productos en el carrito");
            return;
        }
        Double totalPedido=0.0;
        for(CarritoItem carritoItem : carritoItems){
            totalPedido+=(carritoItem.getCantidad()*carritoItem.getPrecio_unitario());
        }
        LocalDateTime fecha = LocalDateTime.now();
        Pedido pedido = new Pedido(usuario,fecha,"NUEVO",totalPedido);
        Pedido pedido1=null;
        Boolean estado=true;
        if(admonPedido.agregarPedido(pedido)){
            logger.info("Pedido agregado correctamente. Email: {}",usuario.getCorreo());
            mostrar("Pedido agregado correctamente");
            for(CarritoItem carritoItem : carritoItems){
                pedido1 = admonPedido.obtenerIDPedido(usuario,fecha);
                DetPedido detPedido=new DetPedido(pedido1,carritoItem.getProducto(),carritoItem.getCantidad(),carritoItem.getPrecio_unitario());
                if(!admonPedidoItem.agregarItemPedido(detPedido)) {
                    mostrar("Error al comprar. Intentelo de nuevo mas tarde.");
                    logger.error("No se agrego item de pedido. Id {}", pedido1.getId_pedido());
                    if(admonPedido.eliminarPedido(pedido1)) {
                        logger.info("Se elimino el pedido. Id pedido: {}", pedido1.getId_pedido());
                    }else{
                        logger.error("Error al eliminar pedido. Id pedido: {}", pedido1.getId_pedido());
                    }
                    estado=false;
                    break;
                }
            }
        }else{
            estado=false;
            mostrar("Error al comprar. Intentelo de nuevo mas tarde.");
            logger.error("No se puedo agregar el pedido. Email: {}",usuario.getCorreo());
        }
        if(estado){
            Carrito carrito=admonCarrito.obtenerCarrito(usuario);
            admonCarritoItem.eliminarItemsCarrito(carrito.getId_carrito());
            admonCarrito.eliminarCarrito(usuario);
            try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/carrito-cliente-pago.fxml"));
                Parent vista = loader.load();
                CarritoClientePagoController carritoClientePagoController = loader.getController();
                carritoClientePagoController.setUsuario(usuario);
                carritoClientePagoController.setPedido(pedido1);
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

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void onClicEliminar(ActionEvent actionEvent) {
        CarritoItem item = tablaCarrito.getSelectionModel().getSelectedItem();
        Integer idCarrito = admonCarrito.obtenerCarritoActivo(usuario);
        if(admonCarrito.eliminarItem(item)) {
            mostrar("Item eliminado correctamente");
        }else{
            mostrar("Error al eliminar item.");
        }
        cargarItems();
        botonEliminar.setDisable(true);
    }

    public void clicTablaProductos(MouseEvent mouseEvent) {
        CarritoItem item= tablaCarrito.getSelectionModel().getSelectedItem();
        if(item != null){
            this.estadoActual = Estado.ELEGIR;
            botonEliminar.setDisable(false);
        } else {
            this.estadoActual = Estado.NAVEGAR;
            botonEliminar.setDisable(true);
        }
    }
}

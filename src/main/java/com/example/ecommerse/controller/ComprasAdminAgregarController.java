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
import javafx.util.Callback;

import java.time.LocalDateTime;
import java.util.LinkedList;

public class ComprasAdminAgregarController {
    @FXML
    private Button botonEliminar;
    @FXML
    private Button botonConfirmar;
    @FXML
    private TableView<ProductoCompra> tablaProductos;
    @FXML
    private TableView<Proveedor> tablaProveedores;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<ProductoCompra> listaProductosCompra;
    private ObservableList<Proveedor> listaProveedores;
    private LinkedList<Producto> productosSeleccionados = new LinkedList<>();
    private Estado estadoActual;
    private AdmonProveedor admonProveedor=new AdmonProveedor();
    private AdmonCompra admonCompra = new AdmonCompra();
    private AdmonDetCompra admonDetCompra = new AdmonDetCompra();
    private AdmonInventario admonInventario = new AdmonInventario();
    private AdmonMovInventario admonMov = new AdmonMovInventario();
    private Integer estado;
    private ProductoCompra productoCompra;
    private AdmonRecoAbasto admonRecoAbasto = new AdmonRecoAbasto();
    private RecoAbasto recoAbasto;

    public ComprasAdminAgregarController() {
        this.estadoActual=Estado.NAVEGAR;
    }

    public void setProductosSeleccionados(LinkedList<Producto> productosSeleccionados) {
        this.productosSeleccionados = productosSeleccionados;
    }

    public void setEstado(Integer estado) {
        this.estado=estado;
    }

    public void setProductoCompra(ProductoCompra productoCompra,RecoAbasto recoAbasto) {
        this.productoCompra=productoCompra;
        this.recoAbasto=recoAbasto;
    }

    public void initialize(){
        TableColumn<ProductoCompra, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<ProductoCompra, String> colDescripcion = new TableColumn<>("Descripción");
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        TableColumn<ProductoCompra, String> colSku = new TableColumn<>("SKU");
        colSku.setCellValueFactory(new PropertyValueFactory<>("sku"));
        TableColumn<Producto, String> colCategoria = new TableColumn<>("Categoría");
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        TableColumn<Producto, Double> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio_unitario"));
        TableColumn<ProductoCompra, Integer> colCantidad = new TableColumn<>("Cantidad");
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colCantidad.setCellFactory(new Callback<>() {
            @Override
            public TableCell<ProductoCompra, Integer> call(TableColumn<ProductoCompra, Integer> param) {
                return new TableCell<>() {
                    private Spinner<Integer> spinner;
                    private javafx.beans.value.ChangeListener<Integer> listener;
                    @Override
                    protected void updateItem(Integer item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                            return;
                        }
                        ProductoCompra prodCompra = getTableView().getItems().get(getIndex());
                        if (spinner == null) {
                            spinner = new Spinner<>();
                            spinner.setEditable(true);
                            spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 1000, 1));
                        }
                        if (listener != null) {
                            spinner.valueProperty().removeListener(listener);
                        }
                        spinner.getValueFactory().setValue(prodCompra.getCantidad());
                        listener = (obs, oldVal, newVal) -> {
                            if (newVal != null) {
                                prodCompra.setCantidad(newVal);
                            }
                        };
                        spinner.valueProperty().addListener(listener);
                        setGraphic(spinner);
                    }
                };
            }
        });
        tablaProductos.getColumns().addAll(colNombre, colDescripcion, colSku, colCantidad);

        TableColumn<Proveedor, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id_proveedor"));
        TableColumn<Proveedor, String> colNombreProveedor = new TableColumn<>("Nombre");
        colNombreProveedor.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<Proveedor, String> colContacto = new TableColumn<>("Contacto");
        colContacto.setCellValueFactory(new PropertyValueFactory<>("contacto"));
        TableColumn<Proveedor, String> colTelefono = new TableColumn<>("Telefono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        TableColumn<Proveedor, String> colCorreo = new TableColumn<>("Correo");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        TableColumn<Proveedor, Integer> colActivo = new TableColumn<>("Activo");
        colActivo.setCellValueFactory(new PropertyValueFactory<>("activo"));
        tablaProveedores.getColumns().addAll(colId,colNombreProveedor,colContacto,colTelefono,colCorreo,colActivo);
    }

    public void cargarTablas(){
        listaProductosCompra = FXCollections.observableArrayList();
        if(estado==1) {
            for (Producto producto : productosSeleccionados) {
                listaProductosCompra.add(new ProductoCompra(producto));
            }
        }else{
            listaProductosCompra.add(productoCompra);
        }
        tablaProductos.setItems(listaProductosCompra);

        listaProveedores = FXCollections.observableArrayList();
        listaProveedores.addAll(admonProveedor.obtenerProveedoresActivos());
        tablaProveedores.setItems(listaProveedores);

        botonEliminar.setDisable(true);
        botonConfirmar.setDisable(true);

    }

    public void clicTablaProductos(MouseEvent mouseEvent) {
        if (tablaProductos.getSelectionModel().getSelectedItem() != null) {
            botonEliminar.setDisable(false);
        } else {
            botonEliminar.setDisable(true);
        }
    }

    public void clicTablaProveedores(MouseEvent mouseEvent) {
        if (tablaProveedores.getSelectionModel().getSelectedItem() != null) {
            botonConfirmar.setDisable(false);
        } else {
            botonConfirmar.setDisable(true);
        }
    }

    public void onClicVolver(ActionEvent actionEvent) {
        volver();
    }

    public void volver(){
        if(estado==1) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/compras-admin-productos.fxml"));
                Parent vista = loader.load();
                ComprasAdminProductosController comprasAdminProductosController = loader.getController();
                comprasAdminProductosController.setProductosSeleccionados(productosSeleccionados);
                comprasAdminProductosController.cargarProductos();
                panePequeno.getChildren().setAll(vista);
                AnchorPane.setTopAnchor(vista, 0.0);
                AnchorPane.setBottomAnchor(vista, 0.0);
                AnchorPane.setLeftAnchor(vista, 0.0);
                AnchorPane.setRightAnchor(vista, 0.0);
            } catch (Exception ex) {
                System.err.println(ex);
            }
        }else{
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/recomendaciones-admin.fxml"));
                Parent vista = loader.load();
                RecomendacionesAdminController recomendacionesAdminController = loader.getController();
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

    public void onClicConfirmar(ActionEvent actionEvent) {
        Proveedor proveedor = tablaProveedores.getSelectionModel().getSelectedItem();
        if (proveedor == null) {
            mostrar("Seleccione un proveedor para realizar la compra");
            return;
        }
        if(listaProductosCompra.isEmpty()){
            mostrar("No hay productos seleccionados para confirmar");
            return;
        }
        double total = 0;
        for (ProductoCompra producto : listaProductosCompra) {
            total += producto.getPrecio_unitario() * producto.getCantidad();
        }
        LocalDateTime fechaCompra = LocalDateTime.now();
        Compra compra = new Compra(proveedor, fechaCompra, "PENDIENTE", total);
        if (!admonCompra.agregarCompra(compra)) {
            mostrar("Error al registrar la compra");
            return;
        }
        Compra compra1 = admonCompra.obtenerCompra(compra);
        if (compra1 == null) {
            mostrar("Error al obtener ID de la compra");
            return;
        }
        for (ProductoCompra producto : listaProductosCompra) {
            DetCompra det=new DetCompra(compra1,producto.getProducto(),producto.getCantidad(),producto.getPrecio_unitario());
            admonDetCompra.agregarDetalle(det);
        }
        if(estado==2) {
            admonRecoAbasto.marcarRecomendacionComoAtendida(recoAbasto.getId_recomendacion());
        }
        mostrar("Compra registrada correctamente");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/compras-admin.fxml"));
            Parent vista = loader.load();
            ComprasAdminController comprasAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicEliminar(ActionEvent actionEvent) {
        ProductoCompra producto = tablaProductos.getSelectionModel().getSelectedItem();
        if (producto != null) {
            listaProductosCompra.remove(producto);
            tablaProductos.refresh();
            for(Producto producto1 : productosSeleccionados){
                if(producto1.getSku().equals(producto.getSku())){
                    productosSeleccionados.remove(producto1);
                    break;
                }
            }
        }
        tablaProductos.getSelectionModel().clearSelection();
        botonEliminar.setDisable(true);
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}

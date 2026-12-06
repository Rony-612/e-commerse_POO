package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCategoria;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class ProductosAdminEditarController {
    @FXML
    private TextField textNombre;
    @FXML
    private TextField textDescripcion;
    @FXML
    private TextField textSku;
    @FXML
    private TextField textPrecio;
    @FXML
    private TableView<Categoria> tablaCategorias;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Categoria> listaCategorias;
    private Producto producto;
    private AdmonCategoria admonCategoria=new AdmonCategoria();
    private AdmonProducto admonProducto=new AdmonProducto();
    private Estado estadoActual=Estado.NAVEGAR;

    public ProductosAdminEditarController() {
        this.estadoActual=Estado.NAVEGAR;
    }

    public void setProducto(Producto producto) {
        this.producto=producto;
        textNombre.setText(producto.getNombre());
        textDescripcion.setText(producto.getDescripcion());
        textSku.setText(producto.getSku());
        textPrecio.setText(String.valueOf(producto.getPrecio_unitario()));
        int fila = -1;
        for (int i = 0; i < tablaCategorias.getItems().size(); i++) {
            Categoria categoria = tablaCategorias.getItems().get(i);
            if (categoria.getId_categoria() == producto.getCategoria().getId_categoria()) {
                fila = i;
                break;
            }
        }
        if (fila != -1) {
            tablaCategorias.getSelectionModel().select(fila);
        }
    }

    public void initialize(){
        TableColumn<Categoria, Integer> colID = new TableColumn<>("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("Id_categoria"));
        TableColumn<Categoria, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        TableColumn<Categoria, String> colDescripcion = new TableColumn<>("Descripcion");
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        tablaCategorias.getColumns().addAll(colID, colNombre, colDescripcion);

        cargarCategorias();
    }

    public void cargarCategorias(){
        listaCategorias = FXCollections.observableArrayList();
        listaCategorias.addAll(admonCategoria.obtenerCategorias());
        tablaCategorias.setItems(listaCategorias);
    }

    public void onClicEditar(ActionEvent actionEvent) {
        Categoria categoria = tablaCategorias.getSelectionModel().getSelectedItem();
        if(textNombre.getText().isEmpty() || textDescripcion.getText().isEmpty() ||  textSku.getText().isEmpty() || textPrecio.getText().isEmpty() || categoria == null){
            mostrar("Debe llenar todos los campos y seleccionar una categoria.");
            return;
        }
        if(admonProducto.existeProductoPorSku(textSku.getText())){
            mostrar("El sku ingresado ya esta registrado");
            return;
        }
        try {
            Double precio=Double.valueOf(textPrecio.getText());
            if(precio<=0){
                mostrar("El precio ingresado no es valido");
                return;
            }
            producto.setNombre(textNombre.getText());
            producto.setDescripcion(textDescripcion.getText());
            producto.setSku(textSku.getText());
            producto.setPrecio_unitario(precio);
            producto.setCategoria(categoria);
            if(admonProducto.editarProducto(producto)){
                mostrar("Producto editado correctamente");
            }else{
                mostrar("Error al editar producto. Intentelo mas tarde");
            }
            volver();
        }catch (Exception ex){
            System.err.println(ex);
            mostrar("El precio unitario debe ser un numero real");
        }
    }

    public void volver(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/productos-admin.fxml"));
            Parent vista = loader.load();
            ProductosAdminController productosAdminController = loader.getController();
            panePequeno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        }catch (Exception ex){
            System.err.println(ex);
        }
    }

    public void onClicVolver(ActionEvent actionEvent) {
        volver();
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void clicTablaCategorias(MouseEvent mouseEvent) {
        Categoria categoria = tablaCategorias.getSelectionModel().getSelectedItem();
        if(categoria != null){
            this.estadoActual = Estado.ELEGIR;
        } else {
            this.estadoActual = Estado.NAVEGAR;
        }
    }
}

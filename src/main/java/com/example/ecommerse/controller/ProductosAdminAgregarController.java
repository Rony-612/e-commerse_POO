package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCategoria;
import com.example.ecommerse.admon.AdmonInventario;
import com.example.ecommerse.admon.AdmonProducto;
import com.example.ecommerse.pojos.Categoria;
import com.example.ecommerse.pojos.Inventario;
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

public class ProductosAdminAgregarController {
    @FXML
    private TextField textNombre;
    @FXML
    private TextField textDescripcion;
    @FXML
    private TextField textSku;
    @FXML
    private TextField textPrecio;
    @FXML
    private TextField textStock;
    @FXML
    private TextField textReorden;
    @FXML
    private TableView<Categoria> tablaCategorias;
    @FXML
    private AnchorPane panePequeno;
    private ObservableList<Categoria> listaCategorias;
    private AdmonCategoria admonCategoria=new AdmonCategoria();
    private AdmonProducto admonProducto=new AdmonProducto();
    private AdmonInventario admonInventario=new AdmonInventario();
    private Estado estadoActual=Estado.NAVEGAR;

    public ProductosAdminAgregarController() {
        this.estadoActual=Estado.NAVEGAR;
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

    public void onClicAgregar(ActionEvent actionEvent) {
        Categoria categoria = tablaCategorias.getSelectionModel().getSelectedItem();
        if(textNombre.getText().isEmpty() || textDescripcion.getText().isEmpty() ||  textSku.getText().isEmpty() || textPrecio.getText().isEmpty() || textStock.getText().isEmpty() || textReorden.getText().isEmpty() || categoria == null){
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
            Integer stock=Integer.valueOf(textStock.getText());
            if(stock<0){
                mostrar("El stock minimo ingresado no es valido");
                return;
            }
            Integer reorden=Integer.valueOf(textReorden.getText());
            if(reorden<0){
                mostrar("El punto reorden ingresado no es valido");
                return;
            }
            Producto producto = new Producto(textNombre.getText(), textDescripcion.getText(), textSku.getText(), categoria, precio, 1);
            if(admonProducto.agregarProducto(producto)){
                Producto producto1=admonProducto.obtenerProductoPorSku(textSku.getText());
                admonInventario.crearInventario(producto1.getId_producto(),stock,reorden);
                mostrar("Producto e inventario agregado correctamente");
            }else{
                mostrar("Error al agregar producto. Intentelo mas tarde");
            }
            volver();
        }catch (Exception ex){
            System.err.println(ex);
            mostrar("El precio unitario debe ser un numero real, el stock minimo y punto reorden numeros enteros");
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

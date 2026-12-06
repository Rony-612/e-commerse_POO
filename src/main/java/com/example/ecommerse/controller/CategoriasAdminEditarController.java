package com.example.ecommerse.controller;

import com.example.ecommerse.admon.AdmonCategoria;
import com.example.ecommerse.pojos.Categoria;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class CategoriasAdminEditarController {
    @FXML
    private TextField textNombre;
    @FXML
    private TextField textDescripcion;
    @FXML
    private AnchorPane panePequeno;
    private Categoria categoria;
    private AdmonCategoria admonCategoria=new AdmonCategoria();

    public void setcategoria(Categoria categoria) {
        this.categoria = categoria;
        textNombre.setText(categoria.getNombre());
        textDescripcion.setText(categoria.getDescripcion());
    }

    public void onClicEditar(ActionEvent actionEvent) {
        if(textNombre.getText().isEmpty() || textDescripcion.getText().isEmpty()){
            mostrar("Debe llenar todos los campos.");
            return;
        }
        if(admonCategoria.existeCategoria(textNombre.getText(), textDescripcion.getText())){
            mostrar("Esta categoria ya esta registrada");
            return;
        }
        categoria.setNombre(textNombre.getText());
        categoria.setDescripcion(textDescripcion.getText());
        if(admonCategoria.editarCategoria(categoria)){
            mostrar("Categoria editada correctamente");
        }else{
            mostrar("Error al editar categoria. Intentelo mas tarde");
        }
        volver();
    }

    public void volver(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ecommerse/categorias-admin.fxml"));
            Parent vista = loader.load();
            CategoriasAdminController categoriasController = loader.getController();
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
}

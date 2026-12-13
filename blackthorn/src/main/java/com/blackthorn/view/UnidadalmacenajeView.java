package com.blackthorn.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UnidadalmacenajeView {
    public Scene productoScene(){
        ComboBox<String> cb_categoria_almacen = new ComboBox<>();

        cb_categoria_almacen.getItems().addAll(
            "Casillero",
            "Bodega mediana",
            "Bodega grande"
        );

        ComboBox<String> cb_estado_almacen = new ComboBox<>();

        cb_estado_almacen.getItems().addAll(
            "Disponible",
            "Arrendado",
            "En Mantenimiento"
        );

        TextField txf_precio_maximo = new TextField();
        txf_precio_maximo.setPromptText("Precio maximo");

        Button btn_guardar = new Button("Guardar");
        Button btn_actualizar = new Button("Actualizar");
        Button btn_eliminar = new Button("Eliminar");
        Button btn_limpiar = new Button("Limpiar");

        TableView<String> tview_datos = new TableView<>();
        
        // Pendiente la indicación de que hacen los botones aquí

        TableColumn <String, String> col_id = new TableColumn<>("ID");
        col_id.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn <String, String> col_estado = new TableColumn<>("Estado");
        col_estado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        TableColumn <String, Integer> col_precio = new TableColumn<>("Precio Mensual");
        col_precio.setCellValueFactory(new PropertyValueFactory<>("precioBase"));

        TableColumn <String, Integer> col_metros = new TableColumn<>("Metros cuadrados");
        col_metros.setCellValueFactory(new PropertyValueFactory<>("metrosCuadrados"));

        tview_datos.getColumns().addAll(col_id, col_estado, col_precio, col_metros);

        VBox vbox_formulario = new VBox(10, cb_categoria_almacen, cb_estado_almacen, txf_precio_maximo);

        HBox hbox_botones = new HBox(10, btn_guardar, btn_actualizar, btn_eliminar, btn_limpiar);

        VBox vbox_tableview = new VBox(10, tview_datos);

        VBox vbox_formulario_y_botones = new VBox(20, vbox_formulario, hbox_botones);

        HBox hbox_todos_los_elementos = new HBox(vbox_formulario_y_botones, vbox_tableview);

        Scene home_scene = new Scene(hbox_todos_los_elementos, 720, 480);

        return home_scene;
    }
}

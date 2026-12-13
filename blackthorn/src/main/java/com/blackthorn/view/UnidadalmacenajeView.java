package com.blackthorn.view;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UnidadalmacenajeView {
    public Scene productoScene(){
        Label lbl_categoria_almacen = new Label("Tipo de almacén: ");
        ComboBox<String> cb_categoria_almacen = new ComboBox<>();
        cb_categoria_almacen.getItems().addAll(
            "Casillero",
            "Bodega mediana",
            "Bodega grande"
        );
        cb_categoria_almacen.setValue("Casillero");

        Label lbl_disponibilidad = new Label("Disponibilidad");
        ComboBox<String> cb_estado_almacen = new ComboBox<>();
        cb_estado_almacen.getItems().addAll(
            "Disponible",
            "Arrendado",
            "En Mantenimiento"
        );
        cb_estado_almacen.setValue("Disponible");

        Label lbl_id = new Label("ID");
        TextField txf_id = new TextField();
        txf_id.setPromptText("Ej: BT-000)");

        Label lbl_precio_base = new Label("Precio base mensual");
        TextField txf_precio_base = new TextField();
        txf_precio_base.setPromptText("Ej: 15000");

        Label lbl_metros = new Label("Metros cuadrados");
        TextField txf_metros_cuadrados = new TextField();
        txf_metros_cuadrados.setPromptText("Ej: 10");

        Label lbl_arrendatario = new Label("ID arrendatario");
        TextField txf_arrendatario = new TextField();
        txf_arrendatario.setPromptText("Ej: 1");

        Label lbl_seguridad = new Label("Tipo de seguridad:");
        ComboBox<String> cbSeguridad = new ComboBox<>();
        cbSeguridad.getItems().addAll("Básico", "Medio", "Alto");
        cbSeguridad.setValue("Básico");

        Label lbl_bodega = new Label("Datos de Bodega:");
        TextField txf_superficie_M2 = new TextField();
        txf_superficie_M2.setPromptText("Superficie M2");

        TextField txf_altura_metros = new TextField();
        txf_altura_metros.setPromptText("Altura (metros)");

        TextField txf_capacidad_kg = new TextField();
        txf_capacidad_kg.setPromptText("Capacidad maxima (kg)");

        CheckBox chk_acceso_vehiculo = new CheckBox("Acceso Vehicular");

        lbl_bodega.setVisible(false);
        lbl_bodega.setManaged(false);
        txf_superficie_M2.setVisible(false);
        txf_superficie_M2.setManaged(false);
        txf_altura_metros.setVisible(false);
        txf_altura_metros.setManaged(false);
        txf_capacidad_kg.setVisible(false);
        txf_capacidad_kg.setManaged(false);
        chk_acceso_vehiculo.setVisible(false);
        chk_acceso_vehiculo.setManaged(false);
        
        cb_categoria_almacen.valueProperty().addListener((obs, valorAnterior, valorNuevo) -> {
            boolean esCasillero = "Casillero".equals(valorNuevo);
            boolean esMediana = "Bodega mediana".equals(valorNuevo);
            boolean esGrande = "Bodega grande".equals(valorNuevo);
            boolean esBodega = esMediana || esGrande;

            lbl_seguridad.setVisible(esCasillero);
            lbl_seguridad.setManaged(esCasillero);
            cbSeguridad.setVisible(esCasillero);
            cbSeguridad.setManaged(esCasillero);

            lbl_bodega.setVisible(esBodega);
            lbl_bodega.setManaged(esBodega);
            txf_superficie_M2.setVisible(esBodega);
            txf_superficie_M2.setManaged(esBodega);
            txf_altura_metros.setVisible(esBodega);
            txf_altura_metros.setManaged(esBodega);
            txf_capacidad_kg.setVisible(esBodega);
            txf_capacidad_kg.setManaged(esBodega);

            chk_acceso_vehiculo.setVisible(esGrande);
            chk_acceso_vehiculo.setManaged(esGrande);
        });

        Button btn_guardar = new Button("Guardar");
        Button btn_actualizar = new Button("Actualizar");
        Button btn_eliminar = new Button("Eliminar");
        Button btn_limpiar = new Button("Limpiar");

        TableView<UnidadAlmacenaje> tview_datos = new TableView<>(unidades);
        
        // Pendiente la indicación de que hacen los botones aquí

        TableColumn <UnidadAlmacenaje, String> col_id = new TableColumn<>("ID");
        col_id.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getId()));

        TableColumn <UnidadAlmacenaje, String> col_estado = new TableColumn<>("Estado");
        col_estado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado));

        TableColumn <UnidadAlmacenaje, Number> col_precio_base = new TableColumn<>("Precio Mensual");
        col_precio_base.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPrecioBaseMensual));

        TableColumn <UnidadAlmacenaje, Number> col_metros = new TableColumn<>("Metros cuadrados");
        col_metros.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMetrosCuadrados()));

        TableColumn <UnidadAlmacenaje, Number> col_arriendo = new TableColumn<>("Arriendo Mensual");
        col_arriendo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().calcularArriendoMensual()));

        tview_datos.getColumns().addAll(col_id, col_estado, col_precio_base, col_metros, col_arriendo);

        tview_datos.setRowFactory(tv -> new TableRow<UnidadAlmacenaje>() {
            protected void updateItem(UnidadAlmacenaje item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty || item.getEstado() == null) {
                    setStyle("");
                    return;
                }

                String estado = item.getEstado().trim();
                if("Disponible".equalsIgnoreCase(estado)) {
                    setStyle("-fx-background-color: #c8e6c9; -fx-text-fill: #111111;");
                } else if("Arrendado".equalsIgnoreCase(estado)) {
                    setStyle("-fx-background-color: #ffcdd2; -fx-text-fill: #111111;");
                } else if ("En Mantenimiento".equalsIgnoreCase(estado)) {
                    setStyle("-fx-background-color: #ffe0b2; -fx-text-fill: #111111;");
                } else {
                    setStyle("");
                }
            }
        });

        

        VBox vbox_formulario = new VBox(10, lbl_categoria_almacen, cb_categoria_almacen, lbl_disponibilidad, cb_estado_almacen, lbl_id, txf_id, lbl_precio_base, txf_precio_base, lbl_metros, txf_metros_cuadrados, chk_acceso_vehiculo);

        HBox hbox_botones = new HBox(10, btn_guardar, btn_actualizar, btn_eliminar, btn_limpiar);

        VBox vbox_tableview = new VBox(10, tview_datos);

        VBox vbox_formulario_y_botones = new VBox(20, vbox_formulario, hbox_botones);

        HBox hbox_todos_los_elementos = new HBox(vbox_formulario_y_botones, vbox_tableview);

        Scene home_scene = new Scene(hbox_todos_los_elementos, 720, 480);

        return home_scene;
    }
}

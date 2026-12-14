package com.blackthorn.view;

import com.blackthorn.dao.UnidadAlmacenajeDAOOracle;
import com.blackthorn.model.BodegaGrande;
import com.blackthorn.model.BodegaMediana;
import com.blackthorn.model.Casillero;
import com.blackthorn.model.UnidadAlmacenaje;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UnidadAlmacenajeView {
    
    private final ObservableList<UnidadAlmacenaje> unidades = FXCollections.observableArrayList();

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
        txf_id.setPromptText("Ej: BT-000");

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
        Button btn_actualizar = new Button("Modificar");
        Button btn_eliminar = new Button("Eliminar");
        Button btn_limpiar = new Button("Limpiar");

        TableView<UnidadAlmacenaje> tview_datos = new TableView<>(unidades);

        tview_datos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionada) -> {
            if (seleccionada == null) {
                return;
            }

            txf_id.setText(seleccionada.getId());
            cb_estado_almacen.setValue(seleccionada.getEstado());
            txf_precio_base.setText(String.valueOf(seleccionada.getPrecioBase()));
            txf_altura_metros.setText(String.valueOf(seleccionada.getMetrosCuadrados()));
            txf_arrendatario.setText(String.valueOf(seleccionada.getArrendatario_id()));

            if (seleccionada instanceof Casillero) {
                Casillero c = (Casillero) seleccionada;
                cb_categoria_almacen.setValue("Casillero");
                cbSeguridad.setValue(c.getTipoSeguridad());
            } else if (seleccionada instanceof BodegaMediana) {
                BodegaMediana bm = (BodegaMediana) seleccionada;
                cb_categoria_almacen.setValue("Bodega mediana");
                txf_superficie_M2.setText(String.valueOf(bm.getSuperficieM2()));
                txf_altura_metros.setText(String.valueOf(bm.getAlturaMetros()));
                txf_capacidad_kg.setText(String.valueOf(bm.getCapacidadMaximaKg()));
            } else if (seleccionada instanceof BodegaGrande) {
                BodegaGrande bg = (BodegaGrande) seleccionada;
                cb_categoria_almacen.setValue("Bodega Grande");
                txf_superficie_M2.setText(String.valueOf(bg.getSuperficieM2()));
                txf_altura_metros.setText(String.valueOf(bg.getAlturaMetros()));
                txf_capacidad_kg.setText(String.valueOf(bg.getCapacidadMaximaKg()));
                chk_acceso_vehiculo.setSelected(bg.getAccesoVehicular());
            }
        });
        

        TableColumn <UnidadAlmacenaje, String> col_id = new TableColumn<>("ID");
        col_id.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getId()));

        TableColumn <UnidadAlmacenaje, String> col_estado = new TableColumn<>("Estado");
        col_estado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));

        TableColumn <UnidadAlmacenaje, Number> col_precio_base = new TableColumn<>("Precio Mensual");
        col_precio_base.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPrecioBase()));

        TableColumn <UnidadAlmacenaje, Number> col_metros = new TableColumn<>("Metros cuadrados");
        col_metros.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getMetrosCuadrados()));

        TableColumn <UnidadAlmacenaje, Number> col_arriendo = new TableColumn<>("Arriendo Mensual");
        col_arriendo.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calcularArriendoMensual()));

        tview_datos.getColumns().addAll(col_id, col_estado, col_precio_base, col_metros, col_arriendo);

        tview_datos.setRowFactory(tv -> new TableRow<UnidadAlmacenaje>() {
            @Override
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

        btn_guardar.setOnAction(e -> {
            try {
                String id = txf_id.getText().trim();
                String estado = cb_estado_almacen.getValue();
                double precioBase = Double.parseDouble(txf_precio_base.getText().trim());
                double metros = Double.parseDouble(txf_metros_cuadrados.getText().trim());
                int arrendatarioId = Integer.parseInt(txf_arrendatario.getText().trim());

                UnidadAlmacenaje nuevaUnidad;
                String tipo = cb_categoria_almacen.getValue();

                if ("Casillero".equals(tipo)) {
                    nuevaUnidad = new Casillero(id, estado, precioBase, metros, arrendatarioId, cbSeguridad.getValue());
                } else if("Bodega mediana".equals(tipo)) {
                    double sup = Double.parseDouble(txf_superficie_M2.getText().trim());
                    double alt = Double.parseDouble(txf_altura_metros.getText().trim());
                    double cap = Double.parseDouble(txf_capacidad_kg.getText().trim());
                    nuevaUnidad = new BodegaMediana(id, estado, precioBase, metros, arrendatarioId, sup, alt, cap);
                } else {
                    double sup = Double.parseDouble(txf_superficie_M2.getText().trim());
                    double alt = Double.parseDouble(txf_altura_metros.getText().trim());
                    double cap = Double.parseDouble(txf_capacidad_kg.getText().trim());
                    boolean vehiculo = chk_acceso_vehiculo.isSelected();
                    nuevaUnidad = new BodegaGrande(id, estado, precioBase, metros, arrendatarioId, sup, alt, cap, vehiculo);
                }

                if (!nuevaUnidad.validarFormatoCodigo(id)) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Formato inválido", "El ID debe seguir el formato BT-XXX (ej: BT-001).");
                    return;
                }

                unidades.add(nuevaUnidad);
            } catch (NumberFormatException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Datos numericos inválidos", "Revisa que precio, metros, arrendatario y medidas sean numeros validos");
            }
        });

        btn_actualizar.setOnAction(e -> {
            UnidadAlmacenaje seleccionada = tview_datos.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona una fila de la tabla para actualizar.");
                return;
            }

            try {
                String id = txf_id.getText().trim();
                if (!seleccionada.validarFormatoCodigo(id)) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Formato inválido", "El ID debe seguir el formato BT-XXX (ej: BT-000).");
                    return;
                }

                String estado = cb_estado_almacen.getValue();
                double precioBase = Double.parseDouble(txf_precio_base.getText().trim());
                double metros = Double.parseDouble(txf_metros_cuadrados.getText().trim());
                int arrendatarioId = Integer.parseInt(txf_arrendatario.getText().trim());
                String tipo = cb_categoria_almacen.getValue();

                int indice = unidades.indexOf(seleccionada);

                if ("Casillero".equals(tipo) && seleccionada instanceof Casillero) {
                    Casillero c = (Casillero) seleccionada;
                    c.setId(id);
                    c.setEstado(estado);
                    c.setPrecioBase(precioBase);
                    c.setMetrosCuadrados(metros);
                    c.setArrendatario_id(arrendatarioId);
                    c.setTipoSeguridad(cbSeguridad.getValue());
                } else if ("Bodega Mediana".equals(tipo) && seleccionada instanceof BodegaMediana) {
                    BodegaMediana bm = (BodegaMediana) seleccionada;
                    bm.setId(id);
                    bm.setEstado(estado);
                    bm.setPrecioBase(precioBase);
                    bm.setMetrosCuadrados(metros);
                    bm.setArrendatario_id(arrendatarioId);
                    bm.setSuperficieM2(Double.parseDouble(txf_superficie_M2.getText().trim()));
                    bm.setAlturaMetros(Double.parseDouble(txf_altura_metros.getText().trim()));
                    bm.setCapacidadMaxima(Double.parseDouble(txf_capacidad_kg.getText().trim()));
                } else if ("Bodega grande".equals(tipo) && seleccionada instanceof BodegaGrande) {
                    BodegaGrande bg = (BodegaGrande) seleccionada;
                    bg.setId(id);
                    bg.setEstado(estado);
                    bg.setPrecioBase(precioBase);
                    bg.setMetrosCuadrados(metros);
                    bg.setArrendatario_id(arrendatarioId);
                    bg.setSuperficieM2(Double.parseDouble(txf_superficie_M2.getText().trim()));
                    bg.setAlturaMetros(Double.parseDouble(txf_altura_metros.getText().trim()));
                    bg.setCapacidadMaximaKg(Double.parseDouble(txf_capacidad_kg.getText().trim()));
                    bg.setAccesoVehicular(chk_acceso_vehiculo.isSelected());
                } else {
            UnidadAlmacenaje reemplazo;
            if ("Casillero".equals(tipo)) {
                reemplazo = new Casillero(id, estado, precioBase, metros, arrendatarioId, cbSeguridad.getValue());
            } else if ("Bodega mediana".equals(tipo)) {
                double sup = Double.parseDouble(txf_superficie_M2.getText().trim());
                double alt = Double.parseDouble(txf_altura_metros.getText().trim());
                double cap = Double.parseDouble(txf_capacidad_kg.getText().trim());
                reemplazo = new BodegaMediana(id, estado, precioBase, metros, arrendatarioId, sup, alt, cap);
            } else {
                double sup = Double.parseDouble(txf_superficie_M2.getText().trim());
                double alt = Double.parseDouble(txf_altura_metros.getText().trim());
                double cap = Double.parseDouble(txf_capacidad_kg.getText().trim());
                boolean vehiculo = chk_acceso_vehiculo.isSelected();
                reemplazo = new BodegaGrande(id, estado, precioBase, metros, arrendatarioId, sup, alt, cap, vehiculo);
            }
            unidades.set(indice, reemplazo);
        }

        tview_datos.refresh();
        }catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "Datos numericos invalidos", "Revisa que precio, metros, arrendatario y medidas sean numeros validos");
        }
    });

        btn_eliminar.setOnAction(e -> {
            UnidadAlmacenaje seleccionada = tview_datos.getSelectionModel().getSelectedItem();
            if (seleccionada != null) {
                unidades.remove(seleccionada);
            }
        });

        btn_limpiar.setOnAction(e -> {
            txf_id.clear();
            txf_precio_base.clear();
            txf_metros_cuadrados.clear();
            txf_arrendatario.clear();
            txf_superficie_M2.clear();
            txf_altura_metros.clear();
            txf_capacidad_kg.clear();
            chk_acceso_vehiculo.setSelected(false);
            cbSeguridad.setValue("Básico");
            cb_estado_almacen.setValue("Disponible");
        });

        VBox vbox_formulario = new VBox(lbl_categoria_almacen, cb_categoria_almacen, lbl_disponibilidad, cb_estado_almacen, lbl_id, txf_id, lbl_precio_base, txf_precio_base, lbl_metros, txf_metros_cuadrados, lbl_arrendatario, txf_arrendatario, lbl_seguridad, cbSeguridad, lbl_bodega, txf_superficie_M2, txf_altura_metros, txf_capacidad_kg, chk_acceso_vehiculo);

        HBox hbox_botones = new HBox(10, btn_guardar, btn_actualizar, btn_eliminar, btn_limpiar);

        VBox vbox_tableview = new VBox(10, tview_datos);

        VBox vbox_formulario_y_botones = new VBox(20, vbox_formulario, hbox_botones);

        HBox hbox_todos_los_elementos = new HBox(15, vbox_formulario_y_botones, vbox_tableview);

        Scene home_scene = new Scene(hbox_todos_los_elementos, 720, 480);

        UnidadAlmacenajeDAOOracle daoOracle = new UnidadAlmacenajeDAOOracle();
        unidades.setAll(daoOracle.obtenerTodos());

        return home_scene;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
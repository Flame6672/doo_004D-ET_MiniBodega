package com.blackthorn;

import com.blackthorn.view.UnidadAlmacenajeView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage stage) throws Exception {
        UnidadAlmacenajeView unidadalmacenajeview = new UnidadAlmacenajeView();

        Scene unidadalmacenaje_scene = unidadalmacenajeview.productoScene();
        stage.setScene(unidadalmacenaje_scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}

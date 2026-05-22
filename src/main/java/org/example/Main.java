package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button boton = new Button("Haz clic aquí");
//Ponemos que el boton ponga un mensaje por consola cuando se presiona
        boton.setOnAction(event -> System.out.println("El boton ha sido pulsado!"));
//Creamos el stackPane para utilizarlo en el boton
        StackPane root = new StackPane(boton);
        Scene scene = new Scene(root, 300, 200);

        primaryStage.setTitle("Ejercicio 15");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
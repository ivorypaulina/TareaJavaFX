package com.example.tareabii;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private TextField txtNombre;
    private TextField txtEdad;

    private ComboBox<String> cmbCarrera;
    private ListView<String> lstMaterias;

    private TextField txtNum1;
    private TextField txtNum2;
    private TextField txtResultado;

    private ComboBox<String> cmbOperacion;

    private Label lblMensaje;

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        root.setStyle("-fx-background-color: #FFF5F7;");

        Label titulo = new Label("ENCUESTA ESTUDIANTIL Y CALCULADORA");

        titulo.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #C67A9E;"
        );

        VBox cabecera = new VBox(titulo);
        cabecera.setPadding(new Insets(15));

        root.setTop(cabecera);

        VBox encuesta = crearEncuesta();
        VBox calculadora = crearCalculadora();

        HBox centro = new HBox(20, encuesta, calculadora);
        centro.setPadding(new Insets(15));

        root.setCenter(centro);

        lblMensaje = new Label("Sistema listo");

        lblMensaje.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-text-fill: #A65C7B;" +
                        "-fx-padding: 10;"
        );

        root.setBottom(lblMensaje);

        Scene scene = new Scene(root, 900, 550);

        stage.setTitle("Tarea JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private VBox crearEncuesta() {

        txtNombre = new TextField();
        txtEdad = new TextField();

        cmbCarrera = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Sistemas",
                        "Software",
                        "Telecomunicaciones",
                        "Electronica"
                )
        );

        lstMaterias = new ListView<>(
                FXCollections.observableArrayList(
                        "Programacion",
                        "Bases de Datos",
                        "Redes",
                        "Matematicas"
                )
        );

        lstMaterias.setPrefHeight(120);

        Button btnRegistrar = new Button("Registrar");
        Button btnLimpiar = new Button("Limpiar");

        btnRegistrar.setStyle(
                "-fx-background-color:#F8BBD0;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
        );

        btnLimpiar.setStyle(
                "-fx-background-color:#E6C87A;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
        );

        btnRegistrar.setOnAction(e -> registrar());
        btnLimpiar.setOnAction(e -> limpiarEncuesta());

        VBox panel = new VBox(
                10,
                new Label("Nombre"),
                txtNombre,
                new Label("Edad"),
                txtEdad,
                new Label("Carrera"),
                cmbCarrera,
                new Label("Materias Favoritas"),
                lstMaterias,
                btnRegistrar,
                btnLimpiar
        );

        panel.setPadding(new Insets(15));

        panel.setStyle(
                "-fx-background-color:#FFF0F5;" +
                        "-fx-border-color:#E6C87A;" +
                        "-fx-border-width:2;" +
                        "-fx-border-radius:10;" +
                        "-fx-background-radius:10;"
        );

        return panel;
    }

    private VBox crearCalculadora() {

        txtNum1 = new TextField();
        txtNum2 = new TextField();

        txtResultado = new TextField();
        txtResultado.setEditable(false);

        cmbOperacion = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Suma",
                        "Resta",
                        "Multiplicacion",
                        "Division",
                        "Promedio",
                        "Potencia"
                )
        );

        Button btnCalcular = new Button("Calcular");
        Button btnLimpiar = new Button("Limpiar");

        btnCalcular.setStyle(
                "-fx-background-color:#F8BBD0;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
        );

        btnLimpiar.setStyle(
                "-fx-background-color:#E6C87A;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
        );

        btnCalcular.setOnAction(e -> calcular());
        btnLimpiar.setOnAction(e -> limpiarCalculo());

        VBox panel = new VBox(
                10,
                new Label("Numero 1"),
                txtNum1,
                new Label("Numero 2"),
                txtNum2,
                new Label("Operacion"),
                cmbOperacion,
                new Label("Resultado"),
                txtResultado,
                btnCalcular,
                btnLimpiar
        );

        panel.setPadding(new Insets(15));

        panel.setStyle(
                "-fx-background-color:#FFF0F5;" +
                        "-fx-border-color:#E6C87A;" +
                        "-fx-border-width:2;" +
                        "-fx-border-radius:10;" +
                        "-fx-background-radius:10;"
        );

        return panel;
    }

    private void registrar() {

        String nombre = txtNombre.getText();
        String edad = txtEdad.getText();

        lblMensaje.setText(
                "Registro exitoso: " + nombre + " | Edad: " + edad
        );
    }

    private void calcular() {

        try {

            double n1 = Double.parseDouble(txtNum1.getText());
            double n2 = Double.parseDouble(txtNum2.getText());

            double resultado = 0;

            switch (cmbOperacion.getValue()) {

                case "Suma":
                    resultado = n1 + n2;
                    break;

                case "Resta":
                    resultado = n1 - n2;
                    break;

                case "Multiplicacion":
                    resultado = n1 * n2;
                    break;

                case "Division":

                    if (n2 == 0) {
                        lblMensaje.setText("No se puede dividir para cero");
                        return;
                    }

                    resultado = n1 / n2;
                    break;

                case "Promedio":
                    resultado = (n1 + n2) / 2;
                    break;

                case "Potencia":
                    resultado = Math.pow(n1, n2);
                    break;
            }

            txtResultado.setText(
                    String.format("%.2f", resultado)
            );

        } catch (Exception e) {

            lblMensaje.setText(
                    "Ingrese numeros validos"
            );
        }
    }

    private void limpiarEncuesta() {

        txtNombre.clear();
        txtEdad.clear();
        cmbCarrera.setValue(null);
        lstMaterias.getSelectionModel().clearSelection();

        lblMensaje.setText("Encuesta limpiada");
    }

    private void limpiarCalculo() {

        txtNum1.clear();
        txtNum2.clear();
        txtResultado.clear();
        cmbOperacion.setValue(null);

        lblMensaje.setText("Calculadora limpiada");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
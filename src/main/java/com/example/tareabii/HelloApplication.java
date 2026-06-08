package com.example.tareabii;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

        root.setStyle("-fx-background-color: linear-gradient(to bottom,#FFF8FA,#FFF0F5);");

        Label titulo = new Label("✦ SISTEMA ESTUDIANTIL ✦");

        titulo.setStyle("-fx-font-size: 30px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #D65A88;");

        Label subtitulo = new Label("Encuesta + Calculos Matematicos | JavaFX");

        subtitulo.setStyle("-fx-font-size: 16px;" + "-fx-text-fill: #B8860B;");

        VBox cabecera = new VBox(10, titulo, subtitulo);
        cabecera.setAlignment(Pos.CENTER);
        cabecera.setPadding(new Insets(20));

        root.setTop(cabecera);

        VBox encuesta = crearEncuesta();
        VBox calculadora = crearCalculadora();

        HBox centro = new HBox(25, encuesta, calculadora);
        centro.setPadding(new Insets(20));

        HBox.setHgrow(encuesta, Priority.ALWAYS);
        HBox.setHgrow(calculadora, Priority.ALWAYS);

        root.setCenter(centro);

        lblMensaje = new Label("Sistema listo. Complete la encuesta.");

        lblMensaje.setStyle("-fx-font-size:14px;" + "-fx-font-weight:bold;" + "-fx-text-fill:#B56576;" +
                        "-fx-padding:12;");

        root.setBottom(lblMensaje);

        Scene scene = new Scene(root, 1100, 700);

        stage.setTitle("Encuesta y Calculadora");
        stage.setScene(scene);
        stage.show();
    }

    private VBox crearEncuesta() {

        txtNombre = new TextField();
        txtEdad = new TextField();

        txtNombre.setPromptText("Ingrese su nombre");
        txtEdad.setPromptText("Ingrese su edad");

        estiloCampo(txtNombre);
        estiloCampo(txtEdad);

        cmbCarrera = new ComboBox<>(
                FXCollections.observableArrayList("Ingenieria en Sistemas", "Software",
                        "Telecomunicaciones", "Electronica")
        );

        cmbCarrera.setPromptText("Seleccione una carrera");

        cmbCarrera.setStyle("-fx-background-color:#FFF0F5;" + "-fx-border-color:#F6B6C8;" +
                        "-fx-border-radius:10;");

        lstMaterias = new ListView<>(
                FXCollections.observableArrayList("Programacion", "Bases de Datos", "Redes",
                        "Matematicas", "Estadistica")
        );

        lstMaterias.setPrefHeight(150);

        Button btnRegistrar = new Button("Registrar");
        Button btnLimpiar = new Button("Limpiar");

        btnRegistrar.setStyle("-fx-background-color:#F9C5D5;" + "-fx-text-fill:#8B3A62;" +
                        "-fx-font-weight:bold;" + "-fx-background-radius:12;");

        btnLimpiar.setStyle("-fx-background-color:#FBE7B2;" + "-fx-text-fill:#9C6B00;" +
                        "-fx-font-weight:bold;" + "-fx-background-radius:12;");

        btnRegistrar.setOnAction(e -> registrar());
        btnLimpiar.setOnAction(e -> limpiarEncuesta());

        VBox panel = new VBox(
                12,
                new Label("Nombre completo"),
                txtNombre,
                new Label("Edad"),
                txtEdad,
                new Label("Carrera"),
                cmbCarrera,
                new Label("Materias favoritas"),
                lstMaterias,
                btnRegistrar,
                btnLimpiar
        );

        panel.setPadding(new Insets(20));

        panel.setStyle("-fx-background-color:#FFF9FB;" + "-fx-border-color:#F2C879;" +
                        "-fx-border-width:2;" + "-fx-border-radius:15;" + "-fx-background-radius:15;");

        return panel;
    }

    private VBox crearCalculadora() {
        txtNum1 = new TextField();
        txtNum2 = new TextField();
        txtResultado = new TextField();

        estiloCampo(txtNum1);
        estiloCampo(txtNum2);
        estiloCampo(txtResultado);

        txtResultado.setEditable(false);

        cmbOperacion = new ComboBox<>(
                FXCollections.observableArrayList("Suma", "Resta", "Multiplicacion", "Division",
                        "Promedio", "Potencia")
        );

        cmbOperacion.setPromptText("Seleccione operacion");

        cmbOperacion.setStyle(
                "-fx-background-color:#FFF0F5;" +
                        "-fx-border-color:#F6B6C8;" +
                        "-fx-border-radius:10;"
        );

        Button btnCalcular = new Button("Calcular");
        Button btnLimpiar = new Button("Limpiar");

        btnCalcular.setStyle(
                "-fx-background-color:#F9C5D5;" +
                        "-fx-text-fill:#8B3A62;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;"
        );

        btnLimpiar.setStyle(
                "-fx-background-color:#FBE7B2;" +
                        "-fx-text-fill:#9C6B00;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;"
        );

        btnCalcular.setOnAction(e -> calcular());
        btnLimpiar.setOnAction(e -> limpiarCalculo());

        VBox panel = new VBox(
                12,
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

        panel.setPadding(new Insets(20));

        panel.setStyle(
                "-fx-background-color:#FFF9FB;" +
                        "-fx-border-color:#F2C879;" +
                        "-fx-border-width:2;" +
                        "-fx-border-radius:15;" +
                        "-fx-background-radius:15;"
        );

        return panel;
    }

    private void estiloCampo(TextField campo) {

        campo.setStyle("-fx-background-radius:10;" + "-fx-border-radius:10;" + "-fx-border-color:#F6B6C8;");
    }

    private void registrar() {
        String nombre = txtNombre.getText();
        String edad = txtEdad.getText();
        String materia = lstMaterias.getSelectionModel().getSelectedItem();

        lblMensaje.setText("Registro: " + nombre + " | Edad: " + edad + " | Materia: " + materia);
    }

    private void calcular() {

        try {

            double n1 = Double.parseDouble(txtNum1.getText());
            double n2 = Double.parseDouble(txtNum2.getText());
            double resultado = 0;

            String op = cmbOperacion.getValue();

            if (op == null) {
                lblMensaje.setText("Seleccione una operacion");
                return;
            }

            switch (op) {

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

            txtResultado.setText(String.format("%.2f", resultado));

        } catch (NumberFormatException e) {
            lblMensaje.setText("Ingrese numeros validos");
        }
    }

    private void limpiarEncuesta() {
        txtNombre.clear();
        txtEdad.clear();
        cmbCarrera.setValue(null);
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
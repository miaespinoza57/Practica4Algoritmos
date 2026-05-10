package com.example.practica4;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TableroGUI extends Application {

    private Juego juego;
    private GridPane grid;
    private Label lblEncontrados;
    private Label lblRestantes;
    private Label lblPuntos;
    private Node seleccionado = null;
    private Pista pistaActual = null;
    @Override
    public void start(Stage stage) {
        mostrarPantallaInicio(stage);
    }

    private void mostrarPantallaInicio(Stage stage) {
        Label titulo = new Label("Number Match");
        titulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #CC0033;");
        ComboBox<Integer> cbFilas = new ComboBox<>();
        ComboBox<Integer> cbColumnas = new ComboBox<>();

        for (int i = 4; i <= 13; i++) cbFilas.getItems().add(i);
        for (int i = 10; i <= 24; i++) cbColumnas.getItems().add(i);

        cbFilas.setValue(4);
        cbColumnas.setValue(10);

        Button btnIniciar = new Button("Iniciar Partida");
        btnIniciar.setStyle("-fx-background-color: #CC0033; -fx-text-fill: white; -fx-font-size: 14px;");

        VBox root = new VBox(20, titulo, new Label("Filas:"), cbFilas, new Label("Columnas:"), cbColumnas, btnIniciar);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: pink;");

        btnIniciar.setOnAction(e -> {
            juego = new Juego(cbFilas.getValue(), cbColumnas.getValue());
            mostrarJuego(stage);
        });
        stage.setScene(new Scene(root, 1000, 700));
        stage.show();
    }

    private void mostrarJuego(Stage stage) {
        BorderPane panelPrincipal = new BorderPane();
        panelPrincipal.setStyle("-fx-padding: 20; -fx-background-color: pink;");
        grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(5);
        dibujarTablero();
        ScrollPane scroll = new ScrollPane(grid);
        scroll.setFitToHeight(true);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        panelPrincipal.setCenter(scroll);

        VBox panelLateral = new VBox(20);
        panelLateral.setAlignment(Pos.TOP_CENTER);
        panelLateral.setStyle("-fx-padding: 0 0 0 20;"); // Margen izquierdo para separar del tablero

        // Botones
        Button btnPista = new Button("Pista");
        Button btnUndo = new Button("Deshacer");
        Button btnAgregarFila = new Button("Agregar fila");

        String estiloBtn = "-fx-min-width: 120px; -fx-background-color: #CC0033; -fx-text-fill: white;";
        btnPista.setStyle(estiloBtn);
        btnUndo.setStyle(estiloBtn);
        btnAgregarFila.setStyle(estiloBtn);

        // Labels de información
        lblEncontrados = new Label("Encontrados: 0");
        lblRestantes = new Label("Restantes: " + juego.getMatchesRestantes());
        lblPuntos = new Label("Suma Total: 0");

        String estiloLabel = "-fx-font-weight: bold; -fx-font-size: 14px;";
        lblEncontrados.setStyle(estiloLabel);
        lblRestantes.setStyle(estiloLabel);
        lblPuntos.setStyle(estiloLabel);

        VBox stats = new VBox(10, lblEncontrados, lblRestantes, lblPuntos);
        stats.setStyle("-fx-background-color: #ffffff; -fx-padding: 15; -fx-border-color: #bdc3c7;");

        panelLateral.getChildren().addAll(new Label("ACCIONES"), btnPista, btnUndo, btnAgregarFila, new Separator(), new Label("ESTADÍSTICAS"), stats);

        panelPrincipal.setRight(panelLateral);
        btnPista.setOnAction(e -> {
            pistaActual = juego.darPista();
            if (pistaActual != null) {
                actualizar(); // Refrescamos para que se pinten los colores
            } else {
                mostrarAlerta("No hay más movimientos posibles.");
            }
        });

        btnUndo.setOnAction(e -> {
            pistaActual = null;
            juego.deshacer();
            actualizar();
        });

        btnAgregarFila.setOnAction(e -> {
            // limite de filas
            if (juego.getTablero().getFilas() < 13) {
                juego.getTablero().agregarFila();
                actualizar();
            } else {
                mostrarAlerta("Límite de filas");
            }
        });

        Scene scene = new Scene(panelPrincipal, 1000, 700);
        stage.setScene(scene);
    }

    private void dibujarTablero() {
        grid.getChildren().clear();
        Tablero t = juego.getTablero();

        for (int i = 0; i < t.getFilas(); i++) {
            for (int j = 0; j < t.getColumnas(); j++) {
                Node nodo = t.getNode(i, j);
                int valorAMostrar = nodo.getNumber();//recupera el codigo
                if (valorAMostrar == 0) {
                    valorAMostrar = buscarValorEnHistorial(nodo);
                }

                Button btn = new Button(String.valueOf(valorAMostrar));
                btn.setPrefSize(45, 45);

                if (nodo.getNumber() == 0) {//
                    btn.setDisable(true); // Ya no se puede clickear
                    btn.setOpacity(0.4);  // tenue
                    btn.setStyle("-fx-background-color: #dcdde1; -fx-text-fill: #7f8c8d; -fx-border-color: #bdc3c7;");
                }
                else {
                    // PRIORIDAD DE COLORES:
                    if (nodo == seleccionado) {
                        // Azul para la selección actual
                        btn.setStyle("-fx-background-color: #CC0033; -fx-text-fill: white; -fx-font-weight: bold;");
                    }
                    else if (pistaActual != null && (nodo == pistaActual.getOrigen() || nodo == pistaActual.getDestino())) {
                        // Amarillo brillante para la pista
                        btn.setStyle("-fx-background-color: #f1c40f; -fx-text-fill: black; -fx-border-color: #f39c12; -fx-border-width: 2;");
                    }
                    else {
                        btn.setStyle("-fx-background-color: #ffffff; -fx-border-color: #ecf0f1; -fx-text-fill: #2c3e50;");
                    }

                    btn.setOnAction(e -> manejarClick(nodo));
                }
                grid.add(btn, j, i);
            }
        }
    }

    /**
     * Encuentra el valor original de un nodo que ahora es 0.
     * Recorre el historial de movimientos de la clase Juego.
     */
    private int buscarValorEnHistorial(Node n) {
        // Accedemos al inicio de la lista simple del historial
        Nodo<Movimiento> actual = juego.getHistorial().getInicio();

        while (actual != null) {
            Movimiento mov = actual.getInfo();
            // Si el nodo coincide con alguno de los dos nodos del movimiento
            if (mov.getN1() == n) return mov.getValor1();
            if (mov.getN2() == n) return mov.getValor2();

            actual = actual.sig();
        }
        return 0; // por si no se muestra
    }

    private void manejarClick(Node nodo) {
        pistaActual = null; // Limpia la pista

        if (seleccionado == null) {
            seleccionado = nodo;
            actualizar();
        } else {
            if (seleccionado == nodo) {
                seleccionado = null;
            } else {
                boolean exito = juego.hacerMovimiento(seleccionado, nodo);
                seleccionado = null;
            }
            actualizar();
            if (juego.juegoTerminado()) {
                mostrarAlerta("¡Fin del juego! No hay más movimientos.");
            }
        }
    }

    private void actualizar() {
        dibujarTablero();
        lblEncontrados.setText("Encontrados: " + juego.getMatchesEncontrados());
        lblRestantes.setText("Restantes: " + juego.getMatchesRestantes());
        lblPuntos.setText("Suma Total: " + juego.getSumaTotalPuntos());
    }

    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Aviso del Sistema");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
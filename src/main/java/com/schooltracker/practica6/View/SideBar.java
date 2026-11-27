package com.schooltracker.practica6.View;

import java.util.LinkedHashMap;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class SideBar extends VBox {

    private static final double SIDEBAR_WIDTH = 250.0;

    private final ComboBox<String> comboColumna;
    private final TextField txtDimension;
    private final CheckBox chkSeleccionarTodos;
    private final Map<String, CheckBox> checksAlgoritmos;
    private final Button btnIniciarOrdenamiento;
    private final Label lblEstado;
    private final Label lblTiemposResumen;

    public SideBar() {
        this.setMinWidth(SIDEBAR_WIDTH);
        this.setPrefWidth(SIDEBAR_WIDTH);
        this.setMaxWidth(SIDEBAR_WIDTH);
        this.setMaxHeight(Double.MAX_VALUE);
        this.getStyleClass().add("side-bar");

        VBox contenido = new VBox(10);
        contenido.setPadding(new Insets(12, 14, 16, 14));
        contenido.setAlignment(Pos.TOP_LEFT);
        contenido.setFillWidth(true);

        // 1. Dataset y columna
        Label lblSeccionDatos = new Label("Conjunto de Datos");
        lblSeccionDatos.getStyleClass().add("sidebar-section-title");

        Label lblColumna = new Label("Columna a ordenar:");
        lblColumna.getStyleClass().add("sidebar-sublabel");

        this.comboColumna = new ComboBox<>();
        this.comboColumna.setMaxWidth(Double.MAX_VALUE);
        this.comboColumna.getStyleClass().add("sidebar-combo");
        this.comboColumna.setPromptText("Selecciona columna...");

        Label lblDimension = new Label("Dimensión (N registros, vacío = todos):");
        lblDimension.getStyleClass().add("sidebar-sublabel");

        this.txtDimension = new TextField();
        this.txtDimension.getStyleClass().add("sidebar-input");
        this.txtDimension.setPromptText("Ej. 1000, 5000, 20000");

        // 2. Algoritmos requeridos en la práctica
        Label lblSeccionAlg = new Label("Métodos de Ordenamiento");
        lblSeccionAlg.getStyleClass().add("sidebar-section-title");

        this.chkSeleccionarTodos = new CheckBox("Seleccionar todos");
        this.chkSeleccionarTodos.getStyleClass().add("sidebar-sublabel");

        this.checksAlgoritmos = new LinkedHashMap<>();
        String[] metodos = {
                "QuickSort",
                "Shell Sort",
                "Selección Directa",
                "MergeSort",
                "Arrays.sort()",
                "Arrays.parallelSort()"
        };

        VBox boxMetodos = new VBox(6);
        for (String metodo : metodos) {
            CheckBox cb = new CheckBox(metodo);
            cb.getStyleClass().add("sidebar-sublabel");
            cb.setSelected(true);
            checksAlgoritmos.put(metodo, cb);
            boxMetodos.getChildren().add(cb);
        }

        // Permitir marcar/desmarcar todos fácilmente
        chkSeleccionarTodos.setSelected(true);
        chkSeleccionarTodos.setOnAction(e -> {
            boolean marcar = chkSeleccionarTodos.isSelected();
            checksAlgoritmos.values().forEach(cb -> cb.setSelected(marcar));
        });

        // 3. Acción y retroalimentación de tiempos
        this.btnIniciarOrdenamiento = new Button("Ejecutar Pruebas");
        this.btnIniciarOrdenamiento.setMaxWidth(Double.MAX_VALUE);
        this.btnIniciarOrdenamiento.getStyleClass().add("boton-toggle");

        this.lblEstado = new Label("Listo para cargar CSV.");
        this.lblEstado.setWrapText(true);
        this.lblEstado.getStyleClass().add("sidebar-feedback");

        Label lblTituloTiempos = new Label("Últimos Tiempos (ns)");
        lblTituloTiempos.getStyleClass().add("sidebar-section-title");

        this.lblTiemposResumen = new Label("Sin ejecuciones aún.");
        this.lblTiemposResumen.setWrapText(true);
        this.lblTiemposResumen.setMaxWidth(Double.MAX_VALUE);
        this.lblTiemposResumen.getStyleClass().add("sidebar-recorrido");

        contenido.getChildren().addAll(
                lblSeccionDatos,
                lblColumna,
                comboColumna,
                lblDimension,
                txtDimension,
                new Separator(),
                lblSeccionAlg,
                chkSeleccionarTodos,
                boxMetodos,
                btnIniciarOrdenamiento,
                lblEstado,
                new Separator(),
                lblTituloTiempos,
                lblTiemposResumen
        );

        ScrollPane scrollPane = new ScrollPane(contenido);
        scrollPane.setFitToWidth(true);
        scrollPane.setMaxHeight(Double.MAX_VALUE);
        scrollPane.getStyleClass().add("sidebar-scroll");
        VBox.setVgrow(scrollPane, javafx.scene.layout.Priority.ALWAYS);

        this.getChildren().add(scrollPane);
    }

    public ComboBox<String> getComboColumna() {
        return comboColumna;
    }

    public TextField getTxtDimension() {
        return txtDimension;
    }

    public CheckBox getChkSeleccionarTodos() {
        return chkSeleccionarTodos;
    }

    public Map<String, CheckBox> getChecksAlgoritmos() {
        return checksAlgoritmos;
    }

    public Button getBtnIniciarOrdenamiento() {
        return btnIniciarOrdenamiento;
    }

    public Label getLblEstado() {
        return lblEstado;
    }

    public Label getLblTiemposResumen() {
        return lblTiemposResumen;
    }
}
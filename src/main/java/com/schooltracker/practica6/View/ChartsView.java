package com.schooltracker.practica6.View;

import java.util.Map;
import javafx.geometry.Insets;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ChartsView extends VBox {

    private final Label lblTitulo;
    private final Label lblSubtitulo;
    private final BarChart<String, Number> barChart;
    private final CategoryAxis xAxis;
    private final NumberAxis yAxis;

    public ChartsView() {
        this.setSpacing(12);
        this.setPadding(new Insets(15));
        this.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        this.getStyleClass().add("charts-view");

        this.lblTitulo = new Label("Análisis de Tiempos de Ordenamiento");
        this.lblTitulo.getStyleClass().add("charts-title");

        this.lblSubtitulo = new Label("Ejecuta pruebas desde la barra lateral para generar mediciones.");
        this.lblSubtitulo.getStyleClass().add("charts-subtitle");

        this.xAxis = new CategoryAxis();
        this.xAxis.setLabel("Algoritmo");

        this.yAxis = new NumberAxis();
        this.yAxis.setLabel("Tiempo (ns)");

        this.barChart = new BarChart<>(xAxis, yAxis);
        this.barChart.setTitle("Comparación de Tiempos de Ejecución");
        this.barChart.setLegendVisible(false);
        this.barChart.setAnimated(false);
        this.barChart.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        this.barChart.getStyleClass().add("benchmark-chart");
        VBox.setVgrow(this.barChart, Priority.ALWAYS);

        this.getChildren().addAll(lblTitulo, lblSubtitulo, barChart);
    }

    public void setEncabezadoResumen(String textoResumen) {
        lblSubtitulo.setText(textoResumen != null ? textoResumen : "");
    }

    public void mostrarTiempos(Map<String, Long> tiemposPorAlgoritmo) {
        barChart.getData().clear();
        if (tiemposPorAlgoritmo == null || tiemposPorAlgoritmo.isEmpty()) {
            return;
        }

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (Map.Entry<String, Long> entry : tiemposPorAlgoritmo.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }

        barChart.getData().add(series);
    }
}
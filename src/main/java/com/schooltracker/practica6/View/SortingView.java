package com.schooltracker.practica6.View;

import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class SortingView extends VBox {

    private final TableView<ObservableList<String>> tabla;
    private final ObservableList<ObservableList<String>> filas;

    public SortingView() {
        this.setPadding(new Insets(10));
        this.setSpacing(8);
        VBox.setVgrow(this, Priority.ALWAYS);

        this.filas = FXCollections.observableArrayList();
        this.tabla = new TableView<>(this.filas);
        this.tabla.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(this.tabla, Priority.ALWAYS);

        this.getChildren().add(this.tabla);
    }

    /**
     * Configura las columnas a partir de los encabezados originales del CSV,
     * limpiando "_" y la palabra redundante "spotify".
     */
    public void configurarColumnas(List<String> encabezadosOriginales) {
        tabla.getColumns().clear();

        for (int i = 0; i < encabezadosOriginales.size(); i++) {
            final int indiceColumna = i;
            String original = encabezadosOriginales.get(i);
            String tituloLimpio = formatearTituloColumna(original);

            TableColumn<ObservableList<String>, String> columna = new TableColumn<>();

            Label headerLabel = new Label(tituloLimpio);
            headerLabel.setTooltip(new Tooltip("Columna original: " + original));
            columna.setGraphic(headerLabel);

            double anchoEstimado = Math.max(95.0, tituloLimpio.length() * 9.0 + 28.0);
            columna.setPrefWidth(anchoEstimado);
            columna.setMinWidth(80.0);

            columna.setCellValueFactory(cellData -> {
                ObservableList<String> fila = cellData.getValue();
                String valor = (fila != null && indiceColumna < fila.size()) ? fila.get(indiceColumna) : "";
                return new SimpleStringProperty(valor);
            });

            tabla.getColumns().add(columna);
        }
    }

    /**
     * Reemplaza las filas mostradas en la tabla sin recrear las columnas.
     */
    public void setFilas(List<ObservableList<String>> nuevasFilas) {
        filas.setAll(nuevasFilas);
    }

    /**
     * Elimina la palabra "spotify", quita "_" y formatea cada palabra con inicial mayúscula.
     */
    public static String formatearTituloColumna(String encabezadoCrudo) {
        if (encabezadoCrudo == null || encabezadoCrudo.isBlank()) {
            return "";
        }

        String sinSpotify = encabezadoCrudo
                .replaceAll("(?i)\\bspotify\\b_?", "")
                .replaceAll("(?i)_?\\bspotify\\b", "")
                .replace('_', ' ')
                .trim()
                .replaceAll("\\s+", " ");

        if (sinSpotify.isEmpty()) {
            sinSpotify = encabezadoCrudo.replace('_', ' ').trim();
        }

        String[] palabras = sinSpotify.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
            String p = palabras[i];
            if (p.isEmpty()) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(p.charAt(0)));
            if (p.length() > 1) {
                sb.append(p.substring(1).toLowerCase());
            }
        }

        return sb.toString();
    }

    public TableView<ObservableList<String>> getTabla() {
        return tabla;
    }

    public ObservableList<ObservableList<String>> getFilas() {
        return filas;
    }
}
package com.schooltracker.practica6.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Rectangle;

public class ColumnChartsStrip extends HBox {

    public enum ColumnKind {
        NUMERIC,
        BOOLEAN,
        STRING
    }

    private static final double STRIP_HEIGHT = 88.0;
    private static final double CHART_WIDTH = 104.0;
    private static final double CHART_HEIGHT = 52.0;
    private static final int HISTOGRAM_BINS = 18;

    private final TableView<ObservableList<String>> tabla;
    private final HBox contenedorCeldas;
    private final Rectangle clipRect;
    private final List<ColumnKind> tiposColumna = new ArrayList<>();
    private final List<VBox> celdasGrafica = new ArrayList<>();

    public ColumnChartsStrip(TableView<ObservableList<String>> tabla) {
        this.tabla = tabla;
        this.setPadding(new Insets(4, 0, 4, 0));
        this.setStyle("-fx-background-color: #f7f9fc; -fx-border-color: #cbd5e1; -fx-border-width: 0 0 1 0;");
        this.setMinHeight(STRIP_HEIGHT);
        this.setPrefHeight(STRIP_HEIGHT);
        this.setMaxHeight(STRIP_HEIGHT);

        this.contenedorCeldas = new HBox(0);
        this.contenedorCeldas.setAlignment(Pos.CENTER_LEFT);
        this.contenedorCeldas.setMinHeight(STRIP_HEIGHT - 8);
        this.contenedorCeldas.setPrefHeight(STRIP_HEIGHT - 8);

        this.clipRect = new Rectangle();
        this.clipRect.widthProperty().bind(this.widthProperty());
        this.clipRect.heightProperty().bind(this.heightProperty());
        this.setClip(this.clipRect);

        this.getChildren().add(this.contenedorCeldas);
        bindHorizontalScroll();
    }

    public void configurarTiposColumna(List<ColumnKind> tipos) {
        tiposColumna.clear();
        celdasGrafica.clear();
        contenedorCeldas.getChildren().clear();

        if (tipos == null || tipos.isEmpty()) {
            return;
        }

        tiposColumna.addAll(tipos);
        List<TableColumn<ObservableList<String>, ?>> cols = tabla.getColumns();

        for (int i = 0; i < tiposColumna.size(); i++) {
            double anchoInicial = (i < cols.size()) ? cols.get(i).getPrefWidth() : 115.0;
            VBox celda = crearCeldaParaTipo(tiposColumna.get(i), anchoInicial);

            if (i < cols.size()) {
                TableColumn<ObservableList<String>, ?> col = cols.get(i);
                celda.minWidthProperty().bind(col.widthProperty());
                celda.prefWidthProperty().bind(col.widthProperty());
                celda.maxWidthProperty().bind(col.widthProperty());
            }

            celdasGrafica.add(celda);
            contenedorCeldas.getChildren().add(celda);
        }

        Platform.runLater(this::sincronizarScrollBar);
    }

    public void actualizarGraficas(List<ObservableList<String>> filas) {
        if (tiposColumna.isEmpty() || celdasGrafica.isEmpty()) {
            return;
        }

        for (int colIdx = 0; colIdx < tiposColumna.size() && colIdx < celdasGrafica.size(); colIdx++) {
            ColumnKind kind = tiposColumna.get(colIdx);
            VBox celda = celdasGrafica.get(colIdx);

            if (kind == ColumnKind.STRING) {
                celda.getChildren().clear();
            } else if (kind == ColumnKind.NUMERIC) {
                List<Double> valores = extraerNumeros(filas, colIdx);
                renderHistograma(celda, valores);
            } else if (kind == ColumnKind.BOOLEAN) {
                BooleanCounts counts = extraerBooleanos(filas, colIdx);
                renderPieBooleano(celda, counts);
            }
        }
    }

    private VBox crearCeldaParaTipo(ColumnKind kind, double anchoInicial) {
        VBox box = new VBox(2);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(2, 4, 2, 4));
        box.setPrefWidth(anchoInicial);
        box.setMinWidth(anchoInicial);
        box.setMaxWidth(anchoInicial);
        box.setPrefHeight(STRIP_HEIGHT - 8);

        if (kind != ColumnKind.STRING) {
            box.setStyle("-fx-border-color: #e2e8f0; -fx-border-width: 0 1 0 0;");
        }
        return box;
    }

    private void renderHistograma(VBox celda, List<Double> valores) {
        celda.getChildren().clear();

        if (valores.isEmpty()) {
            Label vacio = new Label("Sin datos");
            vacio.setStyle("-fx-font-size: 10px; -fx-text-fill: #64748b;");
            celda.getChildren().add(vacio);
            return;
        }

        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        for (double v : valores) {
            if (v < min) min = v;
            if (v > max) max = v;
        }

        int[] bins = new int[HISTOGRAM_BINS];
        int maxBinCount = 1;

        if (Double.compare(min, max) == 0) {
            bins[0] = valores.size();
            maxBinCount = valores.size();
        } else {
            double rango = max - min;
            for (double v : valores) {
                int idx = (int) (((v - min) / rango) * HISTOGRAM_BINS);
                if (idx >= HISTOGRAM_BINS) idx = HISTOGRAM_BINS - 1;
                if (idx < 0) idx = 0;
                bins[idx]++;
                if (bins[idx] > maxBinCount) {
                    maxBinCount = bins[idx];
                }
            }
        }

        Canvas canvas = new Canvas(CHART_WIDTH, CHART_HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        double barWidth = CHART_WIDTH / HISTOGRAM_BINS;
        gc.setFill(Color.web("#3b82f6"));

        for (int i = 0; i < HISTOGRAM_BINS; i++) {
            double ratio = (double) bins[i] / maxBinCount;
            double barHeight = Math.max(bins[i] > 0 ? 2.0 : 0.0, ratio * (CHART_HEIGHT - 4));
            double x = i * barWidth + 0.8;
            double y = CHART_HEIGHT - barHeight;
            gc.fillRect(x, y, Math.max(1.0, barWidth - 1.6), barHeight);
        }

        gc.setStroke(Color.web("#cbd5e1"));
        gc.setLineWidth(1.0);
        gc.strokeLine(0, CHART_HEIGHT - 0.5, CHART_WIDTH, CHART_HEIGHT - 0.5);

        HBox extremos = new HBox();
        extremos.setMaxWidth(CHART_WIDTH);
        extremos.setPrefWidth(CHART_WIDTH);

        Label lblMin = new Label(formatearCorto(min));
        Label lblMax = new Label(formatearCorto(max));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblMin.setStyle("-fx-font-size: 9px; -fx-text-fill: #475569;");
        lblMax.setStyle("-fx-font-size: 9px; -fx-text-fill: #475569;");
        extremos.getChildren().addAll(lblMin, spacer, lblMax);

        celda.getChildren().addAll(canvas, extremos);
    }

    private void renderPieBooleano(VBox celda, BooleanCounts counts) {
        celda.getChildren().clear();
        int total = counts.trueCount + counts.falseCount + counts.nullCount;

        if (total == 0) {
            Label vacio = new Label("Sin datos");
            vacio.setStyle("-fx-font-size: 10px; -fx-text-fill: #64748b;");
            celda.getChildren().add(vacio);
            return;
        }

        HBox row = new HBox(5);
        row.setAlignment(Pos.CENTER);

        double size = 42.0;
        Canvas pie = new Canvas(size, size);
        GraphicsContext gc = pie.getGraphicsContext2D();

        double startAngle = 90.0;
        startAngle = dibujarSector(gc, size, counts.trueCount, total, startAngle, Color.web("#16a34a"));
        startAngle = dibujarSector(gc, size, counts.falseCount, total, startAngle, Color.web("#3b82f6"));
        dibujarSector(gc, size, counts.nullCount, total, startAngle, Color.web("#94a3b8"));

        VBox leyenda = new VBox(1);
        leyenda.setAlignment(Pos.CENTER_LEFT);
        leyenda.getChildren().addAll(
                crearItemLeyenda("true", counts.trueCount, total, "#15803d"),
                crearItemLeyenda("false", counts.falseCount, total, "#1d4ed8"),
                crearItemLeyenda("null", counts.nullCount, total, "#64748b")
        );

        row.getChildren().addAll(pie, leyenda);
        celda.getChildren().add(row);
    }

    private double dibujarSector(GraphicsContext gc, double size, int count, int total, double startAngle, Color color) {
        if (count <= 0 || total <= 0) {
            return startAngle;
        }
        double extent = -(count * 360.0) / total;
        gc.setFill(color);
        gc.fillArc(2, 2, size - 4, size - 4, startAngle, extent, ArcType.ROUND);
        return startAngle + extent;
    }

    private Label crearItemLeyenda(String etiqueta, int count, int total, String hexColor) {
        int pct = (int) Math.round((count * 100.0) / total);
        Label lbl = new Label(etiqueta + " " + pct + "%");
        lbl.setStyle("-fx-font-size: 9px; -fx-text-fill: " + hexColor + ";");
        return lbl;
    }

    private List<Double> extraerNumeros(List<ObservableList<String>> filas, int colIdx) {
        List<Double> nums = new ArrayList<>();
        if (filas == null) {
            return nums;
        }

        for (ObservableList<String> fila : filas) {
            if (fila == null || colIdx >= fila.size()) {
                continue;
            }
            String raw = fila.get(colIdx);
            if (raw == null || raw.isBlank()) {
                continue;
            }
            try {
                double val = Double.parseDouble(raw.trim());
                if (!Double.isNaN(val) && !Double.isInfinite(val)) {
                    nums.add(val);
                }
            } catch (NumberFormatException ignored) {
            }
        }
        return nums;
    }

    private BooleanCounts extraerBooleanos(List<ObservableList<String>> filas, int colIdx) {
        BooleanCounts counts = new BooleanCounts();
        if (filas == null) {
            return counts;
        }

        for (ObservableList<String> fila : filas) {
            if (fila == null || colIdx >= fila.size()) {
                continue;
            }
            String raw = fila.get(colIdx);
            if (raw == null || raw.isBlank() || "null".equalsIgnoreCase(raw.trim())) {
                counts.nullCount++;
                continue;
            }
            String norm = raw.trim().toLowerCase(Locale.ROOT);
            if ("true".equals(norm) || "1".equals(norm)) {
                counts.trueCount++;
            } else if ("false".equals(norm) || "0".equals(norm)) {
                counts.falseCount++;
            } else {
                counts.nullCount++;
            }
        }
        return counts;
    }

    private String formatearCorto(double val) {
        double abs = Math.abs(val);
        if (abs >= 1_000_000) {
            return String.format(Locale.US, "%.1fM", val / 1_000_000.0);
        }
        if (abs >= 1_000) {
            return String.format(Locale.US, "%.1fk", val / 1_000.0);
        }
        if (val == Math.rint(val)) {
            return String.valueOf((long) val);
        }
        return String.format(Locale.US, "%.2f", val);
    }

    private void bindHorizontalScroll() {
        tabla.skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin != null) {
                Platform.runLater(this::sincronizarScrollBar);
            }
        });
        tabla.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                Platform.runLater(this::sincronizarScrollBar);
            }
        });
        this.widthProperty().addListener((obs, oldW, newW) -> sincronizarScrollBar());
    }

    private void sincronizarScrollBar() {
        if (tabla.getScene() == null) {
            return;
        }

        Set<Node> nodes = tabla.lookupAll(".scroll-bar");
        for (Node node : nodes) {
            if (node instanceof ScrollBar) {
                ScrollBar sb = (ScrollBar) node;
                if (sb.getOrientation() == Orientation.HORIZONTAL) {
                    contenedorCeldas.translateXProperty().unbind();
                    contenedorCeldas.translateXProperty().bind(
                            Bindings.createDoubleBinding(() -> {
                                        double min = sb.getMin();
                                        double max = sb.getMax();
                                        double rango = max - min;
                                        if (rango <= 0.0) {
                                            return 0.0;
                                        }
                                        double proporcion = (sb.getValue() - min) / rango;
                                        double anchoTotal = contenedorCeldas.getWidth();
                                        double anchoVisible = this.getWidth();
                                        double maxDesplazamiento = Math.max(0.0, anchoTotal - anchoVisible);
                                        return -proporcion * maxDesplazamiento;
                                    }, sb.valueProperty(), sb.minProperty(), sb.maxProperty(),
                                    contenedorCeldas.widthProperty(), this.widthProperty())
                    );
                    break;
                }
            }
        }
    }

    private static class BooleanCounts {
        int trueCount = 0;
        int falseCount = 0;
        int nullCount = 0;
    }
}
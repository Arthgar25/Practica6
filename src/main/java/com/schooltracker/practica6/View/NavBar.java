package com.schooltracker.practica6.View;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class NavBar extends HBox {

    public enum ViewMode {
        DATA,
        CHARTS,
        BARS
    }

    @FunctionalInterface
    public interface OnViewModeChangeListener {
        void onViewModeChanged(ViewMode mode);
    }

    private static final String TEXT_DATA = "Datos";
    private static final String TEXT_CHARTS = "Graficas";
    private static final String TEXT_BARS = "Barras";
    private static final double BUTTON_WIDTH = 105.0;
    private static final double BUTTON_HEIGHT = 30.0;

    private final Label titleLabel;
    private final HBox actionsBox;
    private final Button btnDatos;
    private final Button btnGraficas;
    private final Button btnBarras;

    private ViewMode selectedMode = ViewMode.DATA;
    private OnViewModeChangeListener onViewModeChangeListener;

    public NavBar(String appTitle) {
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(15);
        this.setMaxWidth(Double.MAX_VALUE);
        this.getStyleClass().add("nav-bar");

        this.titleLabel = new Label(appTitle);
        this.titleLabel.getStyleClass().add("nav-title");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        this.btnDatos = createActionButton(TEXT_DATA, ViewMode.DATA);
        this.btnGraficas = createActionButton(TEXT_CHARTS, ViewMode.CHARTS);
        this.btnBarras = createActionButton(TEXT_BARS, ViewMode.BARS);

        this.actionsBox = new HBox(10);
        this.actionsBox.setAlignment(Pos.CENTER);
        this.actionsBox.getChildren().addAll(btnDatos, btnGraficas, btnBarras);

        this.getChildren().addAll(
                titleLabel,
                spacer,
                actionsBox
        );
    }

    private Button createActionButton(String text, ViewMode mode) {
        Button button = new Button(text);
        button.getStyleClass().add("boton-toggle");

        button.setMinWidth(BUTTON_WIDTH);
        button.setPrefWidth(BUTTON_WIDTH);
        button.setMaxWidth(BUTTON_WIDTH);

        button.setMinHeight(BUTTON_HEIGHT);
        button.setPrefHeight(BUTTON_HEIGHT);
        button.setMaxHeight(BUTTON_HEIGHT);

        button.setOnAction(event -> {
            this.selectedMode = mode;
            if (onViewModeChangeListener != null) {
                onViewModeChangeListener.onViewModeChanged(mode);
            }
        });

        return button;
    }

    public void setOnViewModeChangeListener(OnViewModeChangeListener listener) {
        this.onViewModeChangeListener = listener;
    }

    public ViewMode getSelectedMode() {
        return selectedMode;
    }

    public boolean isShowingCharts() {
        return selectedMode == ViewMode.CHARTS;
    }

    public boolean isShowingBars() {
        return selectedMode == ViewMode.BARS;
    }

    public Label getTitleLabel() {
        return titleLabel;
    }

    public HBox getActionsBox() {
        return actionsBox;
    }

    public Button getBtnDatos() {
        return btnDatos;
    }

    public Button getBtnGraficas() {
        return btnGraficas;
    }

    public Button getBtnBarras() {
        return btnBarras;
    }
}
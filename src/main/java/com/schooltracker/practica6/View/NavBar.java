package com.schooltracker.practica6.View;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class NavBar extends HBox {

    private static final String TEXT_DATA = "Datos";
    private static final String TEXT_CHARTS = "Graficas";

    private final Label titleLabel;
    private final HBox actionsBox;
    private final ToggleButton btnDatosGrafica;

    public NavBar(String appTitle) {
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(15);
        this.setMaxWidth(Double.MAX_VALUE);
        this.getStyleClass().add("nav-bar");

        this.titleLabel = new Label(appTitle);
        this.titleLabel.getStyleClass().add("nav-title");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        this.btnDatosGrafica = new ToggleButton(TEXT_DATA);
        this.btnDatosGrafica.getStyleClass().add("boton-toggle");
        configureToggleText();

        this.actionsBox = new HBox(10);
        this.actionsBox.setAlignment(Pos.CENTER);
        this.actionsBox.getChildren().addAll(btnDatosGrafica);

        this.getChildren().addAll(
                titleLabel,
                spacer,
                actionsBox
        );
    }

    private void configureToggleText() {
        btnDatosGrafica.setText(btnDatosGrafica.isSelected() ? TEXT_CHARTS : TEXT_DATA);
        btnDatosGrafica.selectedProperty().addListener((obs, wasSelected, isSelected) ->
                btnDatosGrafica.setText(isSelected ? TEXT_CHARTS : TEXT_DATA)
        );
    }

    public boolean isShowingCharts() {
        return btnDatosGrafica.isSelected();
    }

    public Label getTitleLabel() {
        return titleLabel;
    }

    public HBox getActionsBox() {
        return actionsBox;
    }

    public ToggleButton getBtnDatosGrafica() {
        return btnDatosGrafica;
    }
}
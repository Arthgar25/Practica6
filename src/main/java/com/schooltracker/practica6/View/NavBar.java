package com.schooltracker.practica6.View;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class NavBar extends HBox {

    private final Label titleLabel;
    private final HBox actionsBox;
    private final Button btnVistaDatos;
    private final Button btnVistaGrafica;
    private final Button btnEjecutar;

    public NavBar(String appTitle) {
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(15);
        this.setMaxWidth(Double.MAX_VALUE);
        this.getStyleClass().add("nav-bar");

        this.titleLabel = new Label(appTitle);
        this.titleLabel.getStyleClass().add("nav-title");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        this.btnVistaDatos = new Button("Datos CSV");
        this.btnVistaDatos.getStyleClass().add("nav-action-button");

        this.btnVistaGrafica = new Button("Gráfica de Tiempos");
        this.btnVistaGrafica.getStyleClass().add("nav-action-button");

        this.btnEjecutar = new Button("Ordenar y Medir");
        this.btnEjecutar.getStyleClass().add("boton-toggle");

        this.actionsBox = new HBox(10);
        this.actionsBox.setAlignment(Pos.CENTER);
        this.actionsBox.getChildren().addAll(btnVistaDatos, btnVistaGrafica, btnEjecutar);

        this.getChildren().addAll(
                titleLabel,
                spacer,
                actionsBox
        );
    }

    public Label getTitleLabel() {
        return titleLabel;
    }

    public HBox getActionsBox() {
        return actionsBox;
    }

    public Button getBtnVistaDatos() {
        return btnVistaDatos;
    }

    public Button getBtnVistaGrafica() {
        return btnVistaGrafica;
    }

    public Button getBtnEjecutar() {
        return btnEjecutar;
    }
}
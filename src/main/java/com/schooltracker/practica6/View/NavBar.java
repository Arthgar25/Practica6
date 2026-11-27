package com.schooltracker.practica6.View;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class NavBar extends HBox {
    private final Label titleLabel;
    private final HBox actionsBox;


    public NavBar(String appTitle) {
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(15);
        this.setMaxWidth(Double.MAX_VALUE);
        this.getStyleClass().add("nav-bar");

        this.titleLabel = new Label(appTitle);
        this.titleLabel.getStyleClass().add("nav-title");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        this.actionsBox = new HBox(10);
        this.actionsBox.setAlignment(Pos.CENTER);

        this.getChildren().addAll(
                titleLabel,
                spacer,
                actionsBox
        );
    }

}